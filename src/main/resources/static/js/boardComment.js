// 댓글 추가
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
function spreadCommentList(bno, page = 1) {
    commentListFromServer(bno, page).then(result => {
        const commentListDiv = document.getElementById("commentList");
        let str = "";

        // result.list로 접근해야 함!
        if (result && result.list && result.list.length > 0) {
            result.list.forEach(cmt => {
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

            const moreBtn = document.getElementById("cmtMoreBtn");

            // currPage, totalPage로 접근
            if (result.currPage < result.totalPage) {
                moreBtn.style.visibility = "visible";
                moreBtn.dataset.page = page + 1;
            } else {
                moreBtn.style.visibility = "hidden";
            }

        } else {
            str = `<div class="text-muted text-center py-4">등록된 댓글이 없습니다.</div>`;
        }
        commentListDiv.innerHTML = str;
    });
}


//비동기 데이터 함수
//댓글 가져오기
async function commentListFromServer(bno, page) {
    try {
        const response = await fetch("/comment/list/" + bno + "/" + page);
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


// 댓글 등록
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

//댓글 수정
async function modifyCommentToServer(cno, content) {
    try {
        const response = await fetch('/comment/modify/' + cno, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({content: content})
        });

        if (!response.ok) {
            throw new Error('Network response was not ok');
        }

        const result = await response.text();
        console.log('Comment modified successfully:', result);
        return result;
    } catch (error) {
        console.error('There was a problem with the fetch operation:', error);
        alert("댓글 수정에 실패했습니다.");
    }
}


// 댓글 삭제
async function deleteCommentFromServer(cno) {
    try {
        const response = await fetch('/comment/delete/' + cno, {
            method: 'DELETE'
        });

        if (!response.ok) {
            throw new Error('Network response was not ok');
        }

        const result = await response.text();
        console.log('Comment deleted successfully:', result);
        return result;
    } catch (error) {
        console.error('There was a problem with the fetch operation:', error);
    }
}


// 클릭 동작 이벤트 처리
document.addEventListener("click", (e) => {
    // 수정 버튼 클릭 시
    if (e.target.classList.contains("cmtModBtn")) {
        const cmtItem = e.target.closest(".cmt-item");
        const cno = cmtItem.getAttribute("data-cno");
        const content = cmtItem.querySelector(".cmt-content").textContent;

        // 모달에 데이터 세팅
        document.getElementById("modalCno").value = cno;
        document.getElementById("modalCmtContent").value = content;
    }

    // 모달 submit 버튼 클릭 시
    if (e.target.id === "modalModBtn") {
        const cno = document.getElementById("modalCno").value;
        const content = document.getElementById("modalCmtContent").value.trim();

        if (!content) {
            alert("댓글 내용을 입력해주세요.");
            return;
        }

        modifyCommentToServer(cno, content).then(result => {
            if (result) {
                // 모달 닫기
                bootstrap.Modal.getInstance(document.getElementById("exampleModal")).hide();
                // 댓글 목록 새로고침
                spreadCommentList(bno);
            }
        });
    }

    // 삭제 버튼 클릭 시
    if (e.target.classList.contains("cmtDelBtn")) {
        const cno = e.target.closest(".cmt-item").getAttribute("data-cno");

        if (confirm("정말 삭제하시겠습니까?")) {
            deleteCommentFromServer(cno).then(result => {
                if (result) {
                    spreadCommentList(bno);
                }
            });
        }
    }

    if (e.target.id == "cmtMoreBtn") {
        const page = parseInt(e.target.dataset.page);

        commentListFromServer(bno, page).then(result => {
            const commentListDiv = document.getElementById("commentList");
            let str = "";

            if (result && result.list && result.list.length > 0) {
                result.list.forEach(cmt => {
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

                // 기존 목록에 추가!
                commentListDiv.innerHTML += str;

                const moreBtn = document.getElementById("cmtMoreBtn");
                if (result.currPage < result.totalPage) {
                    moreBtn.dataset.page = page + 1;
                } else {
                    moreBtn.style.visibility = "hidden";
                }
            }
        });
    }
});