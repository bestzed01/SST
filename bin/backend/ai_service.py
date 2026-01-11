# ai_service.py
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
import requests

app = FastAPI()

DEESEEK_URL = "https://api.deepseek.ai/chat"

class ChatRequest(BaseModel):
    message: str

@app.post("/chat")
def chat(req: ChatRequest):
    payload = {
        "model": "deepseek-chat",
        "messages": [
            {"role": "user", "content": req.message}
        ]
    }

    try:
        r = requests.post(DEESEEK_URL, json=payload, timeout=15)
        r.raise_for_status()
    except Exception as e:
        raise HTTPException(status_code=502, detail="Upstream error: " + str(e))

    data = r.json()
    # HINT: DeepSeek returns choices[0].message.content
    try:
        reply = data["choices"][0]["message"]["content"]
    except Exception as e:
        raise HTTPException(status_code=502, detail="Invalid upstream JSON: " + str(e))

    return {"reply": reply}
