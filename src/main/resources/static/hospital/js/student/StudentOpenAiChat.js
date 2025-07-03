// StudentOpenAiChat.js

document.addEventListener('DOMContentLoaded', () => {
    const chatWindow = document.getElementById('chatWindow');
    const chatInput = document.getElementById('chatInput');
    const sendBtn = document.getElementById('sendBtn');
    const dateEl     = document.getElementById('initialDate');

    let isSending = false; // 중복 전송 방지 플래그

    // 오늘 날짜 문자열 생성
    const d = new Date();
    dateEl.innerText = `${d.getFullYear()}년 ${d.getMonth() + 1}월 ${d.getDate()}일`;

    // 현재 시각 HH:MM 반환
    function getCurrentTime() {
        const d = new Date();
        const hh = String(d.getHours()).padStart(2, '0');
        const mm = String(d.getMinutes()).padStart(2, '0');
        return `${hh}:${mm}`;
    }

    // AI 타이핑 인디케이터 관리
    let typingIndicator = null;

    function showTyping() {
        typingIndicator = document.createElement('div');
        typingIndicator.className = 'd-flex mb-2';
        typingIndicator.innerHTML = `
            <div class="p-2 bg-secondary bg-opacity-25 rounded-3 d-inline-block" style="max-width:70%; word-break:break-word;">
                <div class="d-flex align-items-baseline mb-1">
                    <small class="text-light me-2">AI</small>
                    <span>...</span>
                </div>
            </div>`;
        chatWindow.append(typingIndicator);
        chatWindow.scrollTop = chatWindow.scrollHeight;
    }

    function hideTyping() {
        if (typingIndicator) {
            typingIndicator.remove();
            typingIndicator = null;
        }
    }

    async function sendMessage() {
        if (isSending) return;
        const text = chatInput.value.trim();
        if (!text) return;

        isSending = true;
        sendBtn.disabled = true;
        chatInput.value = '';
        chatInput.focus();

        // 1) 사용자 말풍선
        const timeStr = getCurrentTime();
        const userDiv = document.createElement('div');
        userDiv.className = 'd-flex justify-content-end mb-2';
        userDiv.innerHTML = `
            <div class="p-2 bg-white rounded-3 d-inline-block" style="max-width:70%; word-break:break-word;">
                <div class="d-flex align-items-baseline mb-1">
                    <small class="text-muted me-2">${studentName}</small>
                    <span>${text}</span>
                </div>
                <div class="text-end" style="font-size:0.75rem; color:#6c757d;">${timeStr}</div>
            </div>`;
        chatWindow.append(userDiv);
        chatWindow.scrollTop = chatWindow.scrollHeight;

        // 2) AI 타이핑 표시
        showTyping();

        // 3) OpenAI 요청
        try {
            const res = await fetch('/api/hosp/std/openai/message', {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify({prompt: text})
            });
            const data = await res.json();
            const aiText = data.answer || '죄송합니다. 응답이 없습니다.';

            // 4) AI 응답 말풍선
            hideTyping();
            const aiTime = getCurrentTime();
            const aiDiv = document.createElement('div');
            aiDiv.className = 'd-flex mb-2';
            aiDiv.innerHTML = `
            <div class="p-2 bg-primary text-white rounded-3 d-inline-block" style="max-width:70%; word-break:break-word;">
                <div class="d-flex align-items-baseline mb-1">
                    <small class="text-light me-2" style="white-space: nowrap;">AI:</small>
                    <span>${aiText
                        .replace(/\r\n/g, '\n')     // CRLF 통일
                        .replace(/\n/g, '<br>')}
                    </span>
                </div>
                <div class="text-end" style="font-size:0.75rem; color:rgba(255,255,255,0.7);">
                    ${aiTime}
                </div>
            </div>`;

            chatWindow.append(aiDiv);
            chatWindow.scrollTop = chatWindow.scrollHeight;
        } catch (err) {
            console.error('OpenAI 요청 실패:', err);
            hideTyping();
        } finally {
            isSending = false;
            sendBtn.disabled = false;
        }
    }

    // 이벤트 핸들러
    sendBtn.addEventListener('click', sendMessage);
    chatInput.addEventListener('keydown', e => {
        if (e.key === 'Enter' && !e.isComposing) {
            e.preventDefault();
            sendMessage();
        }
    });
});
