from models import users_collection
from bson.objectid import ObjectId
from services.ai_service import generate_resume_summary

def get_profile(user_id):
    try:
        user = users_collection.find_one({"_id": ObjectId(user_id)})
        if user:
            user['_id'] = str(user['_id'])
            if 'password' in user:
                del user['password']
            return {"success": True, "profile": user}
        return {"success": False, "message": "User not found"}
    except Exception as e:
        return {"success": False, "message": "Invalid User ID"}

def update_profile(user_id, profile_data):
    try:
        # Check if we should automatically generate a resume summary
        if 'skills' in profile_data and 'experience_years' in profile_data:
            summary = generate_resume_summary(
                profile_data['skills'], 
                profile_data['experience_years']
            )
            profile_data['resume_summary'] = summary
            
        result = users_collection.update_one(
            {"_id": ObjectId(user_id)},
            {"$set": profile_data}
        )
        
        if result.modified_count > 0:
            return {"success": True, "message": "Profile updated successfully"}
        return {"success": False, "message": "No changes made or user not found"}
    except Exception as e:
        return {"success": False, "message": str(e)}
