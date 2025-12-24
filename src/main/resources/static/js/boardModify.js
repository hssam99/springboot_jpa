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


// 게시글 삭제 버튼 클릭시
document.getElementById("delBtn").addEventListener("click", function () {
    if (confirm("정말 삭제하시겠습니까?")) {
        document.getElementById("delForm").submit();
    }
});

