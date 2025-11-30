// Параллелограмм
class Parallelogram extends Trapezoid {
    public Parallelogram(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    @Override
    public double area() {
        double base = Math.hypot(getP2().x - getP1().x, getP2().y - getP1().y);
        double height = Math.abs(getP1().y - getP3().y);
        return base * height;
    }
}