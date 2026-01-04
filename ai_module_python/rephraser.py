from transformers import pipeline

_rephraser = None

def _get_rephraser():
    global _rephraser
    if _rephraser is None:
        _rephraser = pipeline('text2text-generation', model='t5-small')
    return _rephraser

def rephrase_text(text, max_length=200):
    r = _get_rephraser()
    out = r(text, max_length=max_length)
    # out is a list of dicts [{'generated_text': '...'}]
    return [o.get('generated_text', '') for o in out]