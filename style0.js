const startProcessEvent = new Event('startProcess');

document.addEventListener('startProcess', ()=>{
    console.log('Custom event "startProcess" has been triggered!');
    alert('Process Started!');
})

const startButton = document.getElementById('startButton');
startButton.addEventListener('click', () => {
    console.log('Button clicked. Triggering custom event...');
    document.dispatchEvent(startProcessEvent);
});