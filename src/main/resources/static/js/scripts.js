/* navbar open-close */
(() => {
    const btn = document.getElementById("mobile-menu-btn");
    const closeBtn = document.getElementById("mobile-drawer-close");
    const drawer = document.getElementById("mobile-drawer");
    const backdrop = document.getElementById("mobile-drawer-backdrop");
    if (!btn || !drawer || !backdrop) return;

    const setOpen = (open) => {
        btn.setAttribute("aria-expanded", String(open));
        drawer.setAttribute("aria-hidden", String(!open));
        drawer.classList.toggle("translate-x-full", !open);
        backdrop.classList.toggle("hidden", !open);
        document.body.classList.toggle("overflow-hidden", open);
    };

    window.setMobileDrawerOpen = setOpen;

    btn.addEventListener("click", () => {
        const isOpen = btn.getAttribute("aria-expanded") === "true";
        setOpen(!isOpen);
    });

    if (closeBtn) {
        closeBtn.addEventListener("click", () => setOpen(false));
    }

    backdrop.addEventListener("click", () => setOpen(false));

    document.addEventListener("keydown", (e) => {
        if (e.key === "Escape" && btn.getAttribute("aria-expanded") === "true") {
            setOpen(false);
        }
    });

    window.addEventListener("resize", () => {
        if (
            window.innerWidth >= 768 &&
            btn.getAttribute("aria-expanded") === "true"
        ) {
            setOpen(false);
        }
    });
})();

/* logout confirmation modal */
(() => {
    const modal = document.getElementById("logout-confirm-modal");
    const cancelBtn = document.getElementById("cancel-logout-btn");
    const popover = document.getElementById("profile-menu-popover");
    const triggers = document.querySelectorAll("[data-open-logout-modal]");

    if (!modal || triggers.length === 0) return;

    const setModalOpen = (open) => {
        if (open) {
            if (typeof window.setMobileDrawerOpen === "function") {
                window.setMobileDrawerOpen(false);
            }
            if (popover && typeof popover.hidePopover === "function") {
                popover.hidePopover();
            }
            modal.classList.remove("hidden");
            modal.classList.add("flex");
            modal.setAttribute("aria-hidden", "false");
            document.body.classList.add("overflow-hidden");
        } else {
            modal.classList.add("hidden");
            modal.classList.remove("flex");
            modal.setAttribute("aria-hidden", "true");
            document.body.classList.remove("overflow-hidden");
        }
    };

    triggers.forEach((btn) => {
        btn.addEventListener("click", () => setModalOpen(true));
    });

    if (cancelBtn) {
        cancelBtn.addEventListener("click", () => setModalOpen(false));
    }

    modal.addEventListener("click", (e) => {
        if (e.target === modal) {
            setModalOpen(false);
        }
    });

    document.addEventListener("keydown", (e) => {
        if (e.key === "Escape" && !modal.classList.contains("hidden")) {
            setModalOpen(false);
        }
    });
})();

/* toast auto-dismiss */
(() => {
    const toast = document.getElementById("app-toast");
    if (!toast) return;
    setTimeout(() => {
        toast.classList.add("opacity-0");
        setTimeout(() => toast.remove(), 300);
    }, 3500);
})();