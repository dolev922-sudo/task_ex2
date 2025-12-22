package assignments.Ex2;

import javax.print.attribute.standard.MediaSize;

;

public class Index2D implements Pixel2D {
    private int _w;
    private int _h;
    public Index2D(int w, int h) {
        _w = w;
        _h = h;
    }
    public Index2D(Pixel2D other) {
        this._w= other.getX();
        this._h= other.getY();
    }
    @Override
    public int getX() {
    return _w;
    }

    @Override
    public int getY() {
        return _h;
    }

    @Override
    public double distance2D(Pixel2D p2) {
     double dx = this.getX() - p2.getX();
     double dy = this.getY() - p2.getY();
     double d = Math.sqrt(dx * dx + dy * dy);
        return d;
    }

    @Override
    public String toString() {
        String ans = null;
        ans = ("("+_w+","+_h+")");
        return ans;
    }

    @Override
    public boolean equals(Object p) {
        boolean ans = true;
        if ( p == null || !(p instanceof Pixel2D)){
            ans = false;
        }
        Pixel2D other = (Pixel2D)p;
        return this.getX() == other.getX() && this.getY() == other.getY();
    }
}
