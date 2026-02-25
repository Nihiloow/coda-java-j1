package ex3;

public class Time {
    private int  hours;
    private int minutes;
    private int seconds;

    public Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        fixTime();
    }

    public int[] timeList() {
        return new int[]{this.hours,this.minutes,this.seconds};
    }

    public void ToString() {
        int[] list = timeList();
        String finalTime = "";
        int tempCount = 0;

        for (int j : list) {
            String temp;
            if (j < 10) {
                temp = "0" + j;
            } else {
                temp = String.format("%s", j);
            }
            tempCount += 1;

            if (tempCount == 3) {
                finalTime += temp;
            } else {
                finalTime += temp + ":";
            }
        }
        System.out.println(finalTime);
    }

    public void fixTime(){
        this.hours = this.hours % 60;
        this.minutes += this.seconds / 60;
        this.seconds = this.seconds % 60;
        this.hours += this.minutes / 60;
        this.minutes = this.minutes % 60;
    }

    public void addSeconds(int seconds) {
        this.seconds += seconds;
        fixTime();
        ToString();
    }
}
