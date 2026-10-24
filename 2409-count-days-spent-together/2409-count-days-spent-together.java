class Solution {
    public int countDaysTogether(String arriveAlice, String leaveAlice,
                                 String arriveBob, String leaveBob) {

        int[] daysInMonth = {31, 28, 31, 30, 31, 30,
                             31, 31, 30, 31, 30, 31};

        int arriveAliceMonth = Integer.parseInt(arriveAlice.substring(0, 2));
        int arriveAliceDay = Integer.parseInt(arriveAlice.substring(3, 5));

        int leaveAliceMonth = Integer.parseInt(leaveAlice.substring(0, 2));
        int leaveAliceDay = Integer.parseInt(leaveAlice.substring(3, 5));

        int arriveBobMonth = Integer.parseInt(arriveBob.substring(0, 2));
        int arriveBobDay = Integer.parseInt(arriveBob.substring(3, 5));

        int leaveBobMonth = Integer.parseInt(leaveBob.substring(0, 2));
        int leaveBobDay = Integer.parseInt(leaveBob.substring(3, 5));

        int aliceStartDay = arriveAliceDay;
        for (int i = 0; i < arriveAliceMonth - 1; i++) {
            aliceStartDay += daysInMonth[i];
        }

        int aliceEndDay = leaveAliceDay;
        for (int i = 0; i < leaveAliceMonth - 1; i++) {
            aliceEndDay += daysInMonth[i];
        }

        int bobStartDay = arriveBobDay;
        for (int i = 0; i < arriveBobMonth - 1; i++) {
            bobStartDay += daysInMonth[i];
        }

        int bobEndDay = leaveBobDay;
        for (int i = 0; i < leaveBobMonth - 1; i++) {
            bobEndDay += daysInMonth[i];
        }

        int overlapStart = Math.max(aliceStartDay, bobStartDay);
        int overlapEnd = Math.min(aliceEndDay, bobEndDay);

        return Math.max(0, overlapEnd - overlapStart + 1);
    }
}