from flask import Blueprint, request, jsonify
from flask_cors import CORS
from services.profile_service import get_profile, update_profile

profile_bp = Blueprint('profile', __name__)
CORS(profile_bp)

@profile_bp.route('/<user_id>', methods=['GET'])
def profile(user_id):
    result = get_profile(user_id)
    return jsonify(result), (200 if result['success'] else 404)

@profile_bp.route('/<user_id>', methods=['PUT'])
def edit_profile(user_id):
    data = request.json
    result = update_profile(user_id, data)
    return jsonify(result), (200 if result['success'] else 400)
