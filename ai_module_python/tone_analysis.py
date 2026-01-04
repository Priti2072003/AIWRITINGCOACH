from transformers import pipeline

# Load the sentiment pipeline once to avoid repeated downloads
_sentiment_pipeline = None

def _get_pipeline():
    global _sentiment_pipeline
    if _sentiment_pipeline is None:
        _sentiment_pipeline = pipeline('sentiment-analysis')
    return _sentiment_pipeline

def analyze_tone(text):
    pipe = _get_pipeline()
    result = pipe(text)
    # result format: [{'label': 'POSITIVE', 'score': 0.99}]
    return result