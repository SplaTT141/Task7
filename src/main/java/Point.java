    public class Point {
        private int x;
        private int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        /**
         * Shows distance from 0;0 coordinates
         * @return distance from 0:0
         */
        public double distanceFromOrigin() {
            return Math.sqrt((x * x) + (y * y));
        }

        /**
         * Shows coordinates of object with added numbers
         * @param dx x-axis coordinates
         * @param dy y-axis coordinates
         */
        public void translate(int dx, int dy) {
            this.x = this.x + dx;
            this.y = this.y + dy;
        }

        /**
         * Shows coordinates of object
         * @return present coordinates
         */
        @Override
        public String toString() {
            return "[" + this.x + ";" + this.y + "]";
        }

        /**
         * Returns distance between two coordinates
         * @param p object that we are comparing to
         * @return distance between coordinates
         */
        public double distance(Point p) {
            return Math.sqrt(Math.pow((p.x - this.x) , 2) + Math.pow((p.y - this.y), 2));
        }

        /**
         * Sets new coordinates of an object
         * @param newX new X-axis coordinates
         * @param newY new Y-axis coordinates
         */
        public void setLocation(int newX, int newY) {
            this.x = newX;
            this.y = newY;
        }
    }