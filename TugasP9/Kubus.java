
package TugasP9;

class Kubus {
private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() { return sisi; }
    public void setSisi(double sisi) { this.sisi = sisi; }

    public double volume() {
        return sisi * sisi * sisi;
    }
}
