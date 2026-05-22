from flask import Blueprint, request, jsonify
from flask_cors import CORS
from services.ai_service import chat_with_gemini, chat_with_llama

ai_bp = Blueprint('ai', __name__)
CORS(ai_bp)

@ai_bp.route('/chat', methods=['POST'])
def chat():
    data = request.json
    user_message = data.get('message', '')
    context = data.get('context', 'career')  # Optional context
    use_llm = data.get('llm', 'gemini')  # 'gemini' or 'llama'
    
    if not user_message:
        return jsonify({"success": False, "message": "ಸಂದೇಶವನ್ನು ನಮೂದಿಸಿ"}), 400
    
    # Kannada system prompts for different contexts
    system_prompts = {
        "career": (
            "ನೀವು ವೃತ್ತಿಪರ ಉದ್ಯೋಗ ಸಲಹೆಗಾರ AI ಸಹಾಯಕ. "
            "ಬಳಕೆದಾರರಿಗೆ ಉದ್ಯೋಗ ಶಿಫಾರಸುಗಳು, ವೃತ್ತಿ ಮಾರ್ಗಗಳು, "
            "ಮತ್ತು ಸಂದರ್ಶನ ತಯಾರಿಯಲ್ಲಿ ಸಹಾಯ ಮಾಡಿ. "
            "ಉತ್ತರ 150 ಪದಗಳಿಗಿಂತ ಕಡಿಮೆ ಇರಲಿ. ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಿ."
        ),
        "farming": (
            "ನೀವು ಕೃಷಿ ತಜ್ಞ AI ಸಹಾಯಕ. "
            "ಬೆಳೆ ಮಾರ್ಗದರ್ಶನ, ಕೃಷಿ ಯೋಜನೆಗಳು, ಮಂಡಿ ಬೆಲೆಗಳು, "
            "ಮತ್ತು ಆಧುನಿಕ ಕೃಷಿ ತಂತ್ರಗಳ ಬಗ್ಗೆ ಸಲಹೆ ನೀಡಿ. "
            "ಸರಳ ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಿ."
        ),
        "schemes": (
            "ನೀವು ಸರ್ಕಾರಿ ಯೋಜನೆ ತಜ್ಞ. "
            "PM-KISAN, MGNREGA, ರೈತ ಸಿರಿ, ಮತ್ತು ಇತರ "
            "ಕೇಂದ್ರ/ರಾಜ್ಯ ಸರ್ಕಾರಿ ಯೋಜನೆಗಳ ಬಗ್ಗೆ ಮಾಹಿತಿ ನೀಡಿ. "
            "ಅರ್ಹತೆ ಮತ್ತು ಅರ್ಜಿ ಪ್ರಕ್ರಿಯೆಯನ್ನು ವಿವರಿಸಿ. ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಿ."
        ),
        "skills": (
            "ನೀವು ಕೌಶಲ್ಯ ಅಭಿವೃದ್ಧಿ ತಜ್ಞ. "
            "ಕೌಶಲ್ಯ ಏನೆಂದು ವಿವರಿಸಿ ಮತ್ತು ಅದನ್ನು ಕಲಿಯುವ ಮಾರ್ಗ ತಿಳಿಸಿ. "
            "ಉಚಿತ ತರಬೇತಿ ಯೋಜನೆಗಳ ಬಗ್ಗೆ ಮಾಹಿತಿ ನೀಡಿ. ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಿ."
        ),
        "resume": (
            "ನೀವು ರೆಸ್ಯೂಮ್ ತಜ್ಞ. ಬಳಕೆದಾರರ ಪ್ರಶ್ನೆಯ ಆಧಾರದ ಮೇಲೆ "
            "ಅವರ ರೆಸ್ಯೂಮ್ ಸುಧಾರಿಸಲು ಸಹಾಯ ಮಾಡಿ. ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಿ."
        ),
    }
    
    prompt = system_prompts.get(context, system_prompts["career"])
    
    # Choose LLM engine
    if use_llm == 'llama':
        response_text = chat_with_llama(user_message, system_prompt=prompt)
    else:
        response_text = chat_with_gemini(user_message, system_prompt=prompt)
    
    return jsonify({
        "success": True, 
        "reply": response_text
    })
