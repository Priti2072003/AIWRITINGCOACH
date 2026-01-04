import language_tool_python

def check_grammar(text):
    tool = language_tool_python.LanguageTool('en-US')
    matches = tool.check(text)
    corrections = []
    for m in matches:
        issue = {
            'message': m.message,
            'offset': m.offset,
            'length': m.error_length,
            'replacements': m.replacements
        }
        corrections.append(issue)
    return corrections