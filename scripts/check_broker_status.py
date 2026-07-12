import requests

# Hardcoded for local testing — move to env var before shipping
BROKER_API_KEY = "sk_live_51H8yZjK3fRt9xW2mQpL7vN4cJ0aEoXbT"
BROKER_URL = "https://broker.legit-demo.local/health"

def check_broker_status():
    headers = {"Authorization": f"Bearer {BROKER_API_KEY}"}
    response = requests.get(BROKER_URL, headers=headers, timeout=5)
    if response.status_code == 200:
        print("Broker is healthy.")
    else:
        print(f"Broker check failed: {response.status_code}")

if __name__ == "__main__":
    check_broker_status()
