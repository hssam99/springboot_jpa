console.log("boardRegister.js connected");

// 입력 필드들
const titleInput = document.querySelector('input[name="title"]');
const writerInput = document.querySelector('input[name="writer"]');
const contentInput = document.querySelector('textarea[name="content"]');
const regBtn = document.getElementById('regBtn');

const fileInput = document.getElementById('fileInput');
const fakeFileBtn = document.getElementById('fakeFileBtn');
const fileCount = document.getElementById('fileCount');
const fileList = document.getElementById('fileList');

// 입력 체크 함수
function checkInputs() {
    const title = titleInput.value.trim();
    const writer = writerInput.value.trim();
    const content = contentInput.value.trim();

    if (title && writer && content) {
        regBtn.disabled = false;
        regBtn.style.backgroundColor = '#495057';
    } else {
        regBtn.disabled = true;
        regBtn.style.backgroundColor = '#adb5bd';
    }
}

// 입력할 때마다 체크
titleInput.addEventListener('input', checkInputs);
writerInput.addEventListener('input', checkInputs);
contentInput.addEventListener('input', checkInputs);


// 버튼 클릭 시 파일 선택창 띄우기
fakeFileBtn.addEventListener('click', () => {
    fileInput.click();
});

const regExp = new RegExp("\\.(exe|sh|bat|jar|msi|dll)$");
const maxSize = 1024 * 1024 * 10; // 10MB

function fileValid(fileName, fileSize) {
    if (regExp.test(fileName)) {
        alert(fileName + "\n업로드 불가능한 파일 형식입니다.");
        return false;
    }
    if (fileSize > maxSize) {
        alert(fileName + "\n파일 크기는 10MB 이내로 가능합니다.");
        return false;
    }
    return true;
}

fileInput.addEventListener('change', event => {
    const files = event.target.files;

    fileList.innerHTML = ""; // 기존 목록 초기화


    if (files.length === 0) {
        fileCount.textContent = "No files selected";
        return;
    }

    let allValid = true;

    for (let file of files) {
        if (!fileValid(file.name, file.size)) {
            allValid = false;
            break;
        }

        // 파일 목록 생성 (디자인)
        const item = document.createElement('div');
        item.style.cssText = "font-size: 0.8rem; color: #6c757d;";
        item.innerHTML = `<i class="bi bi-file-earmark me-1"></i> ${file.name} <span style="font-size:0.7rem; color:#adb5bd;">(${(file.size/1024).toFixed(1)}KB)</span>`;
        fileList.appendChild(item);
    }

    if (!allValid) {
        event.target.value = ""; // 선택 초기화
        fileList.innerHTML = ""; // 목록 초기화
        fileCount.textContent = "No files selected";
        return;
    }

    // 상단 요약 정보 표시
    if (files.length === 1) {
        fileCount.textContent = files[0].name;
    } else {
        fileCount.textContent = files.length + " files selected";
    }


});