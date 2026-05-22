from models import jobs_collection
from bson.objectid import ObjectId

def seed_jobs():
    """Seed Kannada jobs and government schemes for rural Karnataka."""
    if jobs_collection.count_documents({}) == 0:
        sample_jobs = [
            {
                "title": "ಕೃಷಿ ಸಹಾಯಕ",
                "company": "ಕೃಷಿ ಇಲಾಖೆ",
                "required_skills": ["ಕೃಷಿ", "ಕನ್ನಡ"],
                "location": "ಕರ್ನಾಟಕ",
                "category": "ರೈತ"
            },
            {
                "title": "MGNREGA ಕಾರ್ಮಿಕ",
                "company": "ಗ್ರಾಮ ಪಂಚಾಯತ್",
                "required_skills": ["ದೈಹಿಕ ಕೆಲಸ"],
                "location": "ಗ್ರಾಮೀಣ ಕರ್ನಾಟಕ",
                "category": "ಕಾರ್ಮಿಕ"
            },
            {
                "title": "ಅಂಗನವಾಡಿ ಕಾರ್ಯಕರ್ತೆ",
                "company": "ಮಹಿಳಾ ಮತ್ತು ಮಕ್ಕಳ ಅಭಿವೃದ್ಧಿ",
                "required_skills": ["ಕನ್ನಡ", "ಶಿಕ್ಷಣ"],
                "location": "ಕರ್ನಾಟಕ",
                "category": "ಕಾರ್ಮಿಕ"
            },
            {
                "title": "ಡೇಟಾ ಎಂಟ್ರಿ ಆಪರೇಟರ್",
                "company": "ತಾಲ್ಲೂಕು ಕಚೇರಿ",
                "required_skills": ["ಕಂಪ್ಯೂಟರ್", "ಕನ್ನಡ ಟೈಪಿಂಗ್"],
                "location": "ಕರ್ನಾಟಕ",
                "category": "ವಿದ್ಯಾರ್ಥಿ"
            },
            {
                "title": "ಹೈನುಗಾರಿಕೆ ತರಬೇತುದಾರ",
                "company": "KMF",
                "required_skills": ["ಹೈನುಗಾರಿಕೆ", "ಪಶುಸಂಗೋಪನೆ"],
                "location": "ಕರ್ನಾಟಕ",
                "category": "ರೈತ"
            },
            {
                "title": "PM-KISAN ಯೋಜನೆ",
                "company": "ಕೇಂದ್ರ ಸರ್ಕಾರ",
                "required_skills": ["ರೈತ"],
                "location": "ಭಾರತ",
                "category": "ರೈತ"
            },
            {
                "title": "ಕರ್ನಾಟಕ ರೈತ ಸಿರಿ ಯೋಜನೆ",
                "company": "ರಾಜ್ಯ ಸರ್ಕಾರ",
                "required_skills": ["ಸಣ್ಣ ರೈತ"],
                "location": "ಕರ್ನಾಟಕ",
                "category": "ರೈತ"
            },
            {
                "title": "ಡ್ರೈವರ್",
                "company": "ಖಾಸಗಿ ಸಂಸ್ಥೆ",
                "required_skills": ["ಚಾಲನಾ ಪರವಾನಗಿ"],
                "location": "ಬೆಂಗಳೂರು",
                "category": "ಕಾರ್ಮಿಕ"
            },
        ]
        jobs_collection.insert_many(sample_jobs)
        print("ಕನ್ನಡ ಉದ್ಯೋಗಗಳು ಮತ್ತು ಯೋಜನೆಗಳನ್ನು ಡೇಟಾಬೇಸ್‌ಗೆ ಸೇರಿಸಲಾಗಿದೆ!")

def get_all_jobs():
    jobs = list(jobs_collection.find({}))
    for job in jobs:
        job['_id'] = str(job['_id'])
    return jobs

def get_matching_jobs(user_skills):
    """Find jobs where the user has at least one matching skill. Sort by most matches."""
    all_jobs = list(jobs_collection.find({}))
    user_skills_lower = [s.lower() for s in user_skills]
    
    matched_jobs = []
    
    for job in all_jobs:
        job['_id'] = str(job['_id'])
        job_skills_lower = [s.lower() for s in job.get('required_skills', [])]
        
        # Calculate intersection
        matches = set(user_skills_lower).intersection(set(job_skills_lower))
        match_count = len(matches)
        
        if match_count > 0:
            job['match_score'] = match_count
            job['matched_skills'] = list(matches)
            matched_jobs.append(job)
            
    # Sort by highest match score first
    matched_jobs.sort(key=lambda x: x['match_score'], reverse=True)
    return matched_jobs
