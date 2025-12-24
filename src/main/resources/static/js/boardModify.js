console.log("boardModify.js loaded");
console.log(bno);


// 게시글 수정 버튼 클릭시
document.getElementById("modBtn").addEventListener("click", function (e) {
    e.preventDefault()
    if (this.innerText === "modify") {
        // 수정 모드로 전환
        document.getElementById("t").readOnly = false;
        document.getElementById("c").readOnly = false;
        document.getElementById("delBtn").style.display = "none";

        // 댓글 창 없애기
        document.getElementById("commentList").style.display = "none";
        document.getElementById("moreBtnWrapper").style.display = "none";
        document.getElementById("commentInputBox").style.display = "none";

        const backBtn = document.getElementById("backBtn");
        backBtn.textContent = "← 뒤로가기";
        backBtn.setAttribute("href", "javascript:history.back()");

        this.classList.replace("btn-primary", "btn-success");
        this.innerText = "save";
    } else {
        // submit 실행
        document.getElementById("modForm").submit();
    }
});




document.getElementById("delBtn").addEventListener("click", function () {
    if (confirm("정말 삭제하시겠습니까?")) {
        document.getElementById("delForm").submit();
    }
});

document.getElementById("cmtAddBtn").addEventListener("click", function (e) {
    const commenter = document.getElementById("commenter").value.trim();
    const cmtContent = document.getElementById("cmtContent").value.trim();

    if (!commenter || !cmtContent) {
        alert("작성자와 댓글 내용을 모두 입력해주세요.");
        document.getElementById("cmtContent").focus();
        return;
    }

    const commentData = {
        bno: bno,
        commenter: commenter,
        content: cmtContent
    };

    postCommentToServer(commentData).then(result => {
        if (result) {
            // 댓글 추가 후 입력 필드 초기화
            document.getElementById("commenter").value = "";
            document.getElementById("cmtContent").value = "";
            document.getElementById("cmtContent").focus();

            spreadCommentList(bno);
        }
    });
})

// 댓글 화면에 출력
function spreadCommentList(bno) {
    commentListFromServer(bno).then(result => {
        const commentListDiv = document.getElementById("commentList");
        let str = "";

        if (result && result.length > 0) {
            result.forEach(cmt => {
                str += `
<div class="cmt-item py-3" data-cno="${cmt.cno}">
    <div class="d-flex justify-content-between align-items-center mb-1">
        <div class="d-flex align-items-center">
            <span class="fw-bold text-dark me-2" style="font-size: 0.9rem;">
                ${cmt.commenter}
            </span>
            <span class="text-muted" style="font-size: 0.7rem;">
                ${cmt.regDate ? cmt.regDate.replace('T', ' ').substring(0, 16) : ''}
            </span>
        </div>
        <div class="cmt-btns">
            <button type="button" class="btn btn-link p-0 text-decoration-none text-muted cmtModBtn" 
                    style="font-size: 0.7rem;"
                    data-bs-toggle="modal" data-bs-target="#exampleModal">modify</button>
            <span class="text-black-50" style="font-size: 0.6rem; margin: 0 4px;">|</span>
            <button type="button" class="btn btn-link p-0 text-decoration-none text-danger cmtDelBtn" 
                    style="font-size: 0.7rem;">delete</button>
        </div>
    </div>
    <div class="cmt-content text-secondary" 
         style="font-size: 0.85rem; line-height: 1.5; white-space: pre-wrap;">${cmt.content}</div>
</div>`;
            });
        } else {
            str = `<div class="text-muted text-center py-4">등록된 댓글이 없습니다.</div>`;
        }
        commentListDiv.innerHTML = str;
    });
}


//비동기 데이터 함수
//list
async function commentListFromServer(bno) {
    try {
        const response = await fetch("/comment/list/" + bno);
        if (!response.ok) {
            throw new Error("Network response was not ok");
        }
        const result = await response.json();
        console.log(result);
        return result;
    } catch (e) {
        console.log(e);
    }
}


// post
async function postCommentToServer(commentData) {
    try {
        const response = await fetch('/comment/post', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(commentData)
        });

        if (!response.ok) {
            throw new Error('Network response was not ok');
        }

        const result = await response.text();
        console.log('Comment added successfully:', result);
        return result;
    } catch (error) {
        console.error('There was a problem with the fetch operation:', error);
        alert("댓글 등록에 실패했습니다.");
    }
}



// 댓글 수정 모달

