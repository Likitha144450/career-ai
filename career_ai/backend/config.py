import os
from dotenv import load_dotenv

load_dotenv()

class Config:
    # MongoDB settings (defaulting to local connection)
    MONGO_URI = os.getenv("MONGO_URI", "mongodb://localhost:27017/")
    DB_NAME = "career_ai_db"
    
    # Ollama settings (fallback for local LLaMA)
    OLLAMA_URL = os.getenv("OLLAMA_URL", "http://localhost:11434/api/generate")
    LLAMA_MODEL = os.getenv("LLAMA_MODEL", "llama3.2:3b")
    
    # Gemini AI settings (primary for Kannada)
    GEMINI_API_KEY = os.getenv("GEMINI_API_KEY", "")
    
    SECRET_KEY = os.getenv("SECRET_KEY", "super-secret-dev-key")
    JWT_SECRET_KEY = os.getenv("JWT_SECRET_KEY", "career-ai-jwt-secret-2026")
