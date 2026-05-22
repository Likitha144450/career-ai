from flask import Blueprint, request, jsonify
from flask_cors import CORS
from services.auth_service import register_user, login_user

auth_bp = Blueprint('auth', __name__)
CORS(auth_bp)

@auth_bp.route('/register', methods=['POST'])
def register():
    data = request.json
    name = data.get('name')
    email = data.get('email')
    password = data.get('password')
    
    if not all([name, email, password]):
        return jsonify({"success": False, "message": "ಎಲ್ಲಾ ಕ್ಷೇತ್ರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ"}), 400
        
    result = register_user(name, email, password)
    return jsonify(result), (200 if result['success'] else 400)

@auth_bp.route('/login', methods=['POST'])
def login():
    data = request.json
    email = data.get('email')
    password = data.get('password')
    
    if not all([email, password]):
        return jsonify({"success": False, "message": "ಎಲ್ಲಾ ಕ್ಷೇತ್ರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ"}), 400
        
    result = login_user(email, password)
    return jsonify(result), (200 if result['success'] else 401)
