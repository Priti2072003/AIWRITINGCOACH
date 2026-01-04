#!/usr/bin/env python3
import sys
import json
# from flask import Flask, request, jsonify
from grammer_checker import check_grammar
from tone_analysis import analyze_tone
from rephraser import rephrase_text

def main():
    if len(sys.argv) < 2:
        print(json.dumps({'error': 'No text provided'}))
        return
    # If text contains spaces, it may be better to read from stdin; here we assume simple invocation.
    text = sys.argv[1]
    # If you expect longer text, you can join sys.argv[1:]
    if len(sys.argv) > 2:
        text = " ".join(sys.argv[1:])

    grammar = check_grammar(text)
    tone = analyze_tone(text)
    rephrased = rephrase_text(text)
    # Simple scoring logic (example)
    score = 100 - (len(grammar) * 5)
    if score < 0:
        score = 0
    output = {
        'grammar': grammar,
        'tone': tone,
        'rephrased': rephrased,
        'score': score
    }
    print(json.dumps(output))

if __name__ == '__main__':
  main()
