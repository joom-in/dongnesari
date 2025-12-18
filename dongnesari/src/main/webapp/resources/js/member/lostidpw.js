document.addEventListener('DOMContentLoaded', function() {
    
    const contextPath = document.body.dataset.context;

    document.querySelector('#id-find-btn').addEventListener('click', function() {
        window.location.href = contextPath + '/member/idfind';
    })

    document.querySelector('#pw-reset-btn').addEventListener('click', function() {
        window.location.href = contextPath + '/member/pwreset';
    })
    
})