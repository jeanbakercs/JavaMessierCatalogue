public class MessierObject implements Comparable<MessierObject>{

    private String MessierNumber;
    private String NGCICNumber;
    private String CommonName;
    private String Type;
    private double Distance;
    private String Constellation;
    private double ApparentMagnitude;
    private double RightAscension;
    private double Declination;



    MessierObject(String MessierNumber, String NGCICNumber, String CommonName,
                   String Type, double Distance, String Constellation,
                   double ApparentMagnitude, double RightAscension, double Declination) {
        this.MessierNumber = MessierNumber;
        this.NGCICNumber = NGCICNumber;
        this.CommonName = CommonName;
        this.Type = Type;
        this.Distance = Distance;
        this.Constellation = Constellation;
        this.ApparentMagnitude = ApparentMagnitude;
        this.RightAscension = RightAscension;
        this.Declination = Declination;

    }

    public int compareTo(MessierObject obj) {
        return Double.compare(
                this.getApparentMagnitude(),
                obj.getApparentMagnitude()
        );
    }

    public String toString() {
        return MessierNumber + ", " +
                "\"" + NGCICNumber + "\"" + ", " +
                "\"" + CommonName + "\"" + ", " +
                Type + ", " +
                Distance + ", " +
                Constellation + ", " +
                ApparentMagnitude + ", " +
                RightAscension + ", " +
                Declination;
    }

    public String getMessierNumber()
        {return MessierNumber;}
    public String getNGCICNumber()
        {return NGCICNumber;}
    public String getCommonName()
        {return CommonName;}
    public String getType()
        {return Type;}
    public  double getDistance()
        {return Distance;}
    public  String getConstellation()
        {return Constellation;}
    public   double getApparentMagnitude()
        {return ApparentMagnitude;}
    public   double getRightAscension()
        {return RightAscension;}
    public    double getDeclination()
        {return Declination;}

    public static double convertDeclinationToRadians(String decString) {
        // Remove degree/minute/second symbols and split
        decString = decString.replace("°", " ")
                .replace("'", " ")
                .replace("\"", " ")
                .trim();

        String[] parts = decString.split("\\s+");

        double degrees = Double.parseDouble(parts[0]);
        double minutes = Double.parseDouble(parts[1]);
        double seconds = Double.parseDouble(parts[2]);

        // Apply sign to minutes and seconds if degrees is negative
        double sign = (degrees < 0) ? -1 : 1;

        double decimalDegrees = degrees +
                sign * (minutes / 60.0) +
                sign * (seconds / 3600.0);

        // Convert degrees → radians
        return Math.toRadians(decimalDegrees);
    }
}
