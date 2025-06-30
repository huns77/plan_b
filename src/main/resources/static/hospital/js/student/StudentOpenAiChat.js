// src/main/resources/static/hospital/js/student/StudentOpenAiChat.js
document.addEventListener('DOMContentLoaded', () => {
    const chatWindow = document.getElementById('chatWindow');
    const chatInput  = document.getElementById('chatInput');
    const sendBtn    = document.getElementById('sendBtn');

    let isSending = false; // 중복 전송 방지 플래그

    async function sendMessage() {
        if (isSending) return;
        const text = chatInput.value.trim();
        if (!text) return;

        isSending = true;
        sendBtn.disabled = true;
        chatInput.value = '';      // 즉시 클리어
        chatInput.focus();

        // 학생 메시지 오른쪽 정렬
        const userDiv = document.createElement('div');
        userDiv.className = 'd-flex justify-content-end mb-2';
        userDiv.innerHTML = `
      <div class="p-2 bg-white rounded-3" style="max-width:70%;">
        <small class="text-muted">${studentName}</small>
        <p class="mb-0">${text}</p>
      </div>`;
        chatWindow.append(userDiv);
        chatWindow.scrollTop = chatWindow.scrollHeight;

        // OpenAI 요청
        try {
            const res = await fetch('/api/hosp/std/openai/message', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ prompt: text })
            });
            const data   = await res.json();
            const aiText = data.answer || '죄송합니다. 응답이 없습니다.';

            // AI 메시지 왼쪽 정렬
            const aiDiv = document.createElement('div');
            aiDiv.className = 'd-flex mb-2';
            aiDiv.innerHTML = `
        <div class="p-2 bg-primary text-white rounded-3" style="max-width:70%;">
          <small class="text-light">AI</small>
          <p class="mb-0">${aiText}</p>
        </div>`;
            chatWindow.append(aiDiv);
            chatWindow.scrollTop = chatWindow.scrollHeight;
        } catch (err) {
            console.error('OpenAI 요청 실패:', err);
        } finally {
            isSending = false;
            sendBtn.disabled = false;
        }
    }

    // 클릭 이벤트
    sendBtn.addEventListener('click', sendMessage);

    // Enter 키 처리: IME 조합 중일 때는 무시, 기본 동작 방지
    chatInput.addEventListener('keydown', e => {
        if (e.key === 'Enter' && !e.isComposing) {
            e.preventDefault();
            sendMessage();
        }
    });
});
