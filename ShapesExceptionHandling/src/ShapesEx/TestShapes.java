package ShapesEx;

public class TestShapes {
    public static void main (String[] args) throws IllegalArgumentException {

        int length = args.length;

                {

                    try {
                        if (length==1 && Integer.parseInt(args[0])>=1) {
                            Circle c = new Circle (Integer.parseInt(args[0]));
                            c.getDetails();}

                        else if (length==3) {
                            Triangle t = new Triangle (Integer.parseInt(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2]));
                            t.getDetails();}


                        else if (length==2)
                        {
                            if (Integer.parseInt(args[0])==Integer.parseInt(args[1]))
                            {
                                Square s = new Square (Integer.parseInt(args[0]));
                                s.getDetails();
                            }

                            else {
                                Rectangle r = new Rectangle (Integer.parseInt(args[0]), Integer.parseInt(args[1]));
                                r.getDetails();
                            }
                        }

                        for (int i=0; i<length; i++) {
                            if (Integer.parseInt(args[0])<=-1) {
                                throw new IllegalArgumentException("A negative value was passed.\nAn IllegalArgumentException was caught");
                            }
                        }

                        if (length>=4) {
                            throw new IllegalArgumentException("Limit your arguments to a maximum of 3 values.\nAn IllegalArgumentException is caught");
                        }

                        else if (length<1) {
                            throw new IllegalArgumentException("Pass one to three values via command line.\nAn IllegalArgumentException is caught.");
                        }

                    }

                    catch(NumberFormatException nfne){
                        throw new NumberFormatException("An argument contains a String value.\nA NumberFormatException is caught");

                    }

                }

            }

        }
