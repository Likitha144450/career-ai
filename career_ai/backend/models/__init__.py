from pymongo import MongoClient
from config import Config

def get_db():
    client = MongoClient(Config.MONGO_URI)
    db = client[Config.DB_NAME]
    return db

# Initialize collections
db = get_db()
users_collection = db['users']
jobs_collection = db['jobs']
connections_collection = db['connections']
