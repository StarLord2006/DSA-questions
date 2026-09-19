
class Solution {

    public boolean checkOverlap(
        int radius,
        int xCenter,
        int yCenter,
        int x1,
        int y1,
        int x2,
        int y2
    ) {

        // Rectangle ke andar circle center ke closest X coordinate ko find karo
        int closestX = Math.max(x1, Math.min(xCenter, x2));

        // Rectangle ke andar circle center ke closest Y coordinate ko find karo
        int closestY = Math.max(y1, Math.min(yCenter, y2));

        // Circle center se closest rectangle point ka
        // distance squared calculate karo
        int dx = xCenter - closestX;
        int dy = yCenter - closestY;

        int distanceSquared = dx * dx + dy * dy;

        // Agar distance <= radius hai,
        // toh circle aur rectangle overlap karte hain
        return distanceSquared <= radius * radius;
    }
}