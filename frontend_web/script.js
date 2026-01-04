
document.getElementById('analyzeBtn').addEventListener('click', async () => {
    const textInput = document.getElementById('userText');
    const resultDiv = document.getElementById('result');
    const text = textInput.value.trim();

    // 1. Basic Validation
    if (!text) {
        alert('Please enter some text to analyze.');
        return;
    }

    // 2. Loading state
    resultDiv.style.color = "black";
    resultDiv.innerHTML = '<p class="loading">Analyzing your writing... Please wait.</p>';

    try {
        // 3. Send request to Spring Boot Backend
        const res = await fetch('http://127.0.0.1:8080/api/analyze', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ text })
        });

        // 4. Handle backend errors
        if (!res.ok) {
            const errText = await res.text();
            throw new Error(errText || 'Server failed to process the request.');
        }

        // 5. Parse response JSON
        const data = await res.json();

        // 6. Build Grammar HTML
        let grammarHtml = '<ul>';

        if (data.grammar && data.grammar.length > 0) {
            data.grammar.forEach(issue => {
                grammarHtml += `
                    <li>
                        <b>Issue:</b> ${issue.message}
                        (Found: "${text.substring(issue.offset, issue.offset + issue.length)}")
                    </li>
                `;
            });
        } else {
            grammarHtml += '<li>No grammar issues found! Great job.</li>';
        }

        grammarHtml += '</ul>';

        // 7. Safely read other fields
        const toneLabel = data.tone?.[0]?.label || 'Unknown';
        const toneScore = data.tone?.[0]?.score
            ? (data.tone[0].score * 100).toFixed(1)
            : 'N/A';

        const rephrasedText = data.rephrased?.[0] || 'No suggestion available.';

        // 8. Final UI update
        resultDiv.innerHTML = `
            <div class="score-card">
                <h3>Overall Score: ${data.score ?? 'N/A'}/100</h3>
            </div>

            <div class="result-section">
                <h4>Tone Analysis</h4>
                <p>${toneLabel} (${toneScore}% confidence)</p>
            </div>

            <div class="result-section">
                <h4>Suggested Rephrasing</h4>
                <p><i>${rephrasedText}</i></p>
            </div>

            <div class="result-section">
                <h4>Grammar Details</h4>
                ${grammarHtml}
            </div>
        `;

    } catch (e) {
        // 9. Error handling
        console.error('Error:', e);
        resultDiv.style.color = "red";
        resultDiv.innerHTML = `
            <strong>Error:</strong> ${e.message}
            <br>
            <small>Make sure your Java and Python services are both running.</small>
        `;
    }
});

