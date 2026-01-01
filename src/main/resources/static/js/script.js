//const navItems = document.querySelectorAll(".notes_created_day li");
//
//navItems.forEach(item => {
//    item.addEventListener("click", (e) => {
////        e.preventDefault();
//            window.location.href=this.href;
//        navItems.forEach(li => {
//            li.classList.remove("active");
//
//        });
//
//        item.classList.add("active");
//    });
//
//});

//const navToggle = document.querySelectorAll(".nav_list li");
//
//
//navToggle.forEach(element => {
//    element.addEventListener("click", (e) => {
//        // e.bubbles;
//
//        navToggle.forEach(li => {
//            li.classList.remove("active");
//
//        });
//
//        element.classList.add("active");
//    });
//
//});


    const profileIcon = document.getElementById("profileIcon");
    const profileCard = document.getElementById("profileCard");

    profileIcon.addEventListener("click", (e) => {
        e.stopPropagation();
        profileCard.style.display =
            profileCard.style.display === "block" ? "none" : "block";
    });

    document.addEventListener("click", () => {
        profileCard.style.display = "none";
    });



//const navItems = document.querySelectorAll(".notes_created_day li a");
//
//// get keyword from URL
//const params = new URLSearchParams(window.location.search);
//const keyword = params.get("keyword");
//
//navItems.forEach(link => {
//    const li = link.parentElement;
//
//    // clear active
//    li.classList.remove("active");
//
//    // match keyword
//    if (keyword && link.href.includes(keyword=${keyword})) {
//        li.classList.add("active");
//    }
//});
//
//// default underline (Today)
//if (!keyword) {
//    navItems[0].parentElement.classList.add("active");
//}