// Базовый класс
class Quadrilateral {
    private Point p1, p2, p3, p4;

    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
    }

    // Геттеры для наследников
    protected Point getP1() { return p1; }
    protected Point getP2() { return p2; }
    protected Point getP3() { return p3; }
    protected Point getP4() { return p4; }
}