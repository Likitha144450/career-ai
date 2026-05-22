from flask import Blueprint, request, jsonify
from flask_cors import CORS
from services.job_service import get_all_jobs, get_matching_jobs, seed_jobs

job_bp = Blueprint('jobs', __name__)
CORS(job_bp)

@job_bp.before_app_request
def cleanup():
    # Only useful in older Flask versions, but keeping for initialization checks.
    pass

@job_bp.route('/seed', methods=['POST'])
def seed():
    seed_jobs()
    return jsonify({"success": True, "message": "Sample jobs generated"})

@job_bp.route('/', methods=['GET'])
def all_jobs():
    jobs = get_all_jobs()
    return jsonify({"success": True, "jobs": jobs})

@job_bp.route('/match', methods=['POST'])
def match_jobs():
    data = request.json
    user_skills = data.get('skills', [])
    
    matched = get_matching_jobs(user_skills)
    return jsonify({"success": True, "matches": matched})
