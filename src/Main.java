//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner scanner = new Scanner(System.in);
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    LocalTime alarmTime = null;
    String filePath = "src/audio.wav";

    while (alarmTime == null) {
        try {
            System.out.print("Enter an alarm time(HH:MM:SS): ");

            String inputTime = scanner.nextLine();

            alarmTime = LocalTime.parse(inputTime, formatter);

            System.out.println("Alarm time: " + alarmTime);
        } catch (DateTimeException e) {
            System.out.println("Invalid format, please use HH:MM:SS");
        }
    }

    AlarmClock alarmClock = new AlarmClock(alarmTime, filePath, scanner);
    Thread alarmThread = new Thread(alarmClock);
    alarmThread.start();


}
