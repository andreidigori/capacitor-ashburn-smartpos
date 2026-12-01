import { AshburnSmartPos } from 'capacitor-ashburn-smartpos';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    AshburnSmartPos.echo({ value: inputValue })
}
