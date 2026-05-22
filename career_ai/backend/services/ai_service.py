import requests
from config import Config

# Try to import Gemini SDK
try:
    import google.generativeai as genai
    GEMINI_AVAILABLE = True
except ImportError:
    GEMINI_AVAILABLE = False


def _configure_gemini():
    """Configure Gemini API if key is available."""
    if GEMINI_AVAILABLE and Config.GEMINI_API_KEY:
        genai.configure(api_key=Config.GEMINI_API_KEY)
        return True
    return False


def chat_with_gemini(user_message, system_prompt=None):
    """Send a prompt to Gemini 2.0 Flash for Kannada responses."""
    if not _configure_gemini():
        # Fallback to LLaMA if Gemini is not configured
        return chat_with_llama(user_message, system_prompt)
    
    if not system_prompt:
        system_prompt = (
            "ನೀವು \"ಕೆರಿಯರ್ AI\" — ಕರ್ನಾಟಕದ ರೈತರು, ನಿರುದ್ಯೋಗಿಗಳು, "
            "ಮತ್ತು ಗ್ರಾಮೀಣ ಜನರಿಗೆ ಸಹಾಯ ಮಾಡುವ AI ಸಹಾಯಕ. "
            "ನೀವು ಯಾವಾಗಲೂ ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಬೇಕು. "
            "ಸರಳ ಭಾಷೆಯಲ್ಲಿ ಮಾತನಾಡಿ. ಸರ್ಕಾರಿ ಯೋಜನೆಗಳು, ಉದ್ಯೋಗಗಳು, "
            "ಕೃಷಿ ಸಲಹೆ, ಕೌಶಲ್ಯ ಅಭಿವೃದ್ಧಿ ಬಗ್ಗೆ ಸಹಾಯ ಮಾಡಿ. "
            "ಉತ್ತರ 150 ಪದಗಳಿಗಿಂತ ಕಡಿಮೆ ಇರಲಿ."
        )

    try:
        model = genai.GenerativeModel("gemini-2.0-flash")
        chat = model.start_chat(history=[])
        
        full_prompt = f"{system_prompt}\n\nUser: {user_message}"
        response = chat.send_message(full_prompt)
        
        return response.text
    except Exception as e:
        print(f"Error communicating with Gemini: {e}")
        # Fallback to LLaMA
        return chat_with_llama(user_message, system_prompt)


def chat_with_llama(user_message, system_prompt=None):
    """Send a prompt to local LLaMA via Ollama (fallback)."""
    
    if not system_prompt:
        system_prompt = "You are CareerAI, a helpful, professional career advisor. Be concise and practical."
        
    full_prompt = f"{system_prompt}\n\nUser: {user_message}\nAssistant:"
    
    payload = {
        "model": Config.LLAMA_MODEL,
        "prompt": full_prompt,
        "stream": False
    }
    
    try:
        response = requests.post(Config.OLLAMA_URL, json=payload, timeout=30)
        data = response.json()
        return data.get("response", "Sorry, I could not generate a response.")
    except Exception as e:
        print(f"Error communicating with Ollama: {e}")
        return "Error: Could not connect to AI. Ensure Ollama is running or set GEMINI_API_KEY."


def generate_resume_summary(skills, experience_years):
    """Specialized prompt for resume generation in Kannada."""
    prompt = (
        f"ಈ ವ್ಯಕ್ತಿಯ ವೃತ್ತಿಪರ ಸಾರಾಂಶವನ್ನು ಕನ್ನಡದಲ್ಲಿ ಬರೆಯಿರಿ:\n"
        f"ಕೌಶಲ್ಯಗಳು: {', '.join(skills)}\n"
        f"ಅನುಭವ: {experience_years} ವರ್ಷಗಳು\n\n"
        f"50 ಪದಗಳಿಗಿಂತ ಕಡಿಮೆಯಲ್ಲಿ ಬರೆಯಿರಿ. ವೃತ್ತಿಪರ ಧ್ವನಿಯಲ್ಲಿ ಇರಲಿ."
    )
    
    system = "ನೀವು ಒಬ್ಬ ರೆಸ್ಯೂಮ್ ತಜ್ಞರು. ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಿ."
    return chat_with_gemini(prompt, system_prompt=system)
