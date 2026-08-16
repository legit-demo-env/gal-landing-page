import os
from flask import Flask, request

app = Flask(__name__)

@app.route("/ping")
def ping_host():
    host = request.args.get("host")
    # Vulnerable: unsanitized input passed directly to shell command
    os.system("ping -c 1 " + host)
    return "Pinged " + host

if __name__ == "__main__":
    app.run()
