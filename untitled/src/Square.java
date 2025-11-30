// Квадрат
class Square extends Rectangle {
    public Square(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    @Override
    public double area() {
        double side = Math.hypot(getP2().x - getP1().x, getP2().y - getP1().y);
        return side * side;
    }
}