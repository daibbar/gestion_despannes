window.parcEditorFocus = function (event) {
    if (event.status !== 'success') {
        return;
    }

    const editor = document.getElementById('editor');
    const firstField = editor?.querySelector('input:not([type="hidden"]):not([type="submit"]), textarea, select');
    firstField?.focus();
};
