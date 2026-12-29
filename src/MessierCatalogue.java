public class MessierCatalogue {
    private MessierObject[] objects;

    public MessierCatalogue(MessierObject[] objects) {
        this.objects = objects;
    }

    public MessierCatalogue() {
        this.objects = new MessierObject[0];
    }


    public MessierObject[] getObjects() {
        return objects;
    }

    public void setObjects(MessierObject[] objects) {
        this.objects = objects;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (MessierObject obj : objects) {
            sb.append(obj.toString()).append("\n");
        }
        return sb.toString();
    }

    public MessierObject[] ConstellationSort() {
        boolean sorted;

        do {
            sorted = true;


            for (int i = 1; i < objects.length; i++) {

                if (objects[i - 1].getConstellation().compareTo(objects[i].getConstellation()) > 0) {

                    MessierObject tmp = objects[i];
                    objects[i] = objects[i - 1];
                    objects[i - 1] = tmp;

                    sorted = false;

                }
            }
        } while (!sorted);

        return objects;

    }

    public double AverageApparentMagnitude() {
        double sum = 0;
        int count = 0;

        for (MessierObject obj : objects) {
            if (obj.getType().equals("Globular cluster")) {
                sum += obj.getApparentMagnitude();
                count++;
            }
        }

        return sum / count;
    }

    public MessierObject LeastDistantOpenCluster() {
        MessierObject closest = null;

        for (MessierObject oc : objects) {
            if (oc.getType().equals("Open cluster")) {
                if (closest == null) {

                    closest = oc;
                } else {
                    if (oc.getDistance() < closest.getDistance()) {
                        closest = oc;
                    }
                }
            }
        }

        return closest;
    }

    public MessierObject HighestDeclination() {
        MessierObject highest = null;

        for (MessierObject obj : objects) {
            if (obj.getConstellation().equals("Sagittarius")) {
                if (highest == null) {

                    highest = obj;
                } else {
                    if (obj.getDeclination() > highest.getDeclination()) {
                        highest = obj;
                    }
                }
            }
        }

        return highest;
    }
}

