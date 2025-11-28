package relojdigital12v1;

/**
 * Proyecto version 1 de RelojDisplay
 * Lizbeth Rodriguez Avelar
 */
public class ClockDisplay12V1 {

    private NumberDisplay hours;   // 0..11 -> se mostrará 1..12
    private NumberDisplay minutes; // 0..59
    private boolean isPM;          // false = am, true = pm
    private String displayString;

    public ClockDisplay12V1() {
        hours = new NumberDisplay(12); // 0..11
        minutes = new NumberDisplay(60);
        isPM = false; // empieza en am
        updateDisplay();
    }

    public ClockDisplay12V1(int hour, int minute, boolean pm) {
        hours = new NumberDisplay(12);
        minutes = new NumberDisplay(60);
        setTime(hour, minute, pm);
    }

    public void timeTick() {
        minutes.increment();
        if (minutes.getValue() == 0) {      // ha dado la vuelta 59 -> 0
            hours.increment();              // 0..11
            if (hours.getValue() == 0) {    // 11 -> 0 es el paso 11:59 -> 12:00
                isPM = !isPM;               // cambio de am a pm o viceversa
            }
        }
        updateDisplay();
    }

    // hour en 1..12
    public void setTime(int hour, int minute, boolean pm) {
        int internalHour = hour % 12; // 12 -> 0, 1..11 igual
        hours.setValue(internalHour);
        minutes.setValue(minute);
        isPM = pm;
        updateDisplay();
    }

    public String getTime() {
        return displayString;
    }

    private void updateDisplay() {
        int h = hours.getValue(); // 0..11
        int displayHour = (h == 0) ? 12 : h;

        String hourStr = (displayHour < 10 ? "0" : "") + displayHour;
        String sufijo = isPM ? "pm" : "am";

        displayString = hourStr + ":" + minutes.getDisplayValue() + sufijo;
    }
}

