import bcrypt
import jwt
import datetime
from models import users_collection
from config import Config

def hash_password(password):
    """Hash password using bcrypt."""
    return bcrypt.hashpw(password.encode('utf-8'), bcrypt.gensalt()).decode('utf-8')

def check_password(password, hashed):
    """Verify password against bcrypt hash."""
    return bcrypt.checkpw(password.encode('utf-8'), hashed.encode('utf-8'))

def generate_token(user_id, name, email):
    """Generate a JWT token for authenticated users."""
    payload = {
        'user_id': str(user_id),
        'name': name,
        'email': email,
        'exp': datetime.datetime.utcnow() + datetime.timedelta(days=30)
    }
    return jwt.encode(payload, Config.JWT_SECRET_KEY, algorithm='HS256')

def register_user(name, email, password):
    # Check if user exists
    if users_collection.find_one({"email": email}):
        return {"success": False, "message": "Email already exists"}
        
    user_data = {
        "name": name,
        "email": email,
        "password": hash_password(password),
        "skills": [],
        "education": "",
        "experience_years": 0,
        "category": ""  # ರೈತ / ವಿದ್ಯಾರ್ಥಿ / ಕಾರ್ಮಿಕ
    }
    
    users_collection.insert_one(user_data)
    return {"success": True, "message": "ನೋಂದಣಿ ಯಶಸ್ವಿಯಾಗಿದೆ"}  # Registration successful

def login_user(email, password):
    user = users_collection.find_one({"email": email})
    
    if user and check_password(password, user['password']):
        user_id = str(user['_id'])
        token = generate_token(user_id, user['name'], user['email'])
        
        # Build user response (no password)
        user_response = {
            '_id': user_id,
            'name': user['name'],
            'email': user['email'],
            'skills': user.get('skills', []),
            'education': user.get('education', ''),
            'experience_years': user.get('experience_years', 0),
            'category': user.get('category', '')
        }
        
        return {"success": True, "user": user_response, "token": token}
    
    return {"success": False, "message": "ಇಮೇಲ್ ಅಥವಾ ಪಾಸ್‌ವರ್ಡ್ ತಪ್ಪಾಗಿದೆ"}  # Invalid email or password
