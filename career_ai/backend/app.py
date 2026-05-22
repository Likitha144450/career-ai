from flask import Flask
from flask_cors import CORS

from routes.auth_routes import auth_bp
from routes.profile_routes import profile_bp
from routes.job_routes import job_bp
from routes.ai_routes import ai_bp

def create_app():
    app = Flask(__name__)
    CORS(app) # Allow all origins for dev

    # Register API blueprints
    app.register_blueprint(auth_bp, url_prefix='/api/auth')
    app.register_blueprint(profile_bp, url_prefix='/api/profile')
    app.register_blueprint(job_bp, url_prefix='/api/jobs')
    app.register_blueprint(ai_bp, url_prefix='/api/ai')
    
    @app.route('/api/health', methods=['GET'])
    def health_check():
        return {"status": "healthy"}, 200

    # Auto-seed jobs if empty
    from services.job_service import seed_jobs
    seed_jobs()

    return app

if __name__ == '__main__':
    app = create_app()
    app.run(debug=True, port=5000)
