import java.util.*;


public class Polynom {

    ArrayList<Term> polynom = new ArrayList<>();

    public Polynom(double[] coefficient, int[] exponent) {
        if (coefficient.length != exponent.length)
            throw new IllegalArgumentException("Arrays must be the same length");
        for (int i = 0; i < coefficient.length; i++) {
            polynom.add(i, new Term(coefficient[i], exponent[i]));
        }
        //sort
        polynom.sort(new Comparator<Term>() {
            @Override
            public int compare(Term t1, Term t2) {
                return Integer.compare(t2.getExponent(), t1.getExponent());
            }
        });
    }

    //return polynom size
    private int size() {
        return polynom.size();
    }

    //return polynom Term in specific index
    private Term getTerm(int index) {
        return polynom.get(index);
    }

    @Override
    public String toString() {
        if (polynom.isEmpty()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.polynom.size(); i++) {
            Term term = getTerm(i);
            double coef = term.getCoefficient();

            if (i > 0) {
                if (coef >= 0) {
                    sb.append("+");
                }//negative valus
            }
            sb.append(term);
        }
        return sb.toString();

    }


    public Polynom plus(Polynom other) {
        return combine(other, 1);

    }


    public Polynom minus(Polynom other) {
        return combine(other, -1);
    }

    //-------combine------//
    /*This function responsible to combine 2 polynoms to 1 by adding or substruct
       Depending on the sign - 1 represents plus -1 represents minus*/
    private Polynom combine(Polynom other, int sign) {
        Map<Integer, Double> map1 = this.toMap();//putting the 2 polynoms to map
        Map<Integer, Double> map2 = other.toMap();

        for (Map.Entry<Integer, Double> entry : map2.entrySet()) {//for every object in map 2
            int exp = entry.getKey();
            double coef = entry.getValue();
            map1.put(exp, map1.getOrDefault(exp, 0.0) + sign * coef);//if there are object in map 1 with same exponent sum them
        }
        double[] coeffs = new double[map1.size()];
        int[] exps = new int[map1.size()];
        int i = 0;
        for (Map.Entry<Integer, Double> entry : map1.entrySet()) {//translating to 2 arrays the new polynom values
            exps[i] = entry.getKey();
            coeffs[i] = entry.getValue();
            i++;
        }
        return new Polynom(coeffs, exps);//creaing new polynom with polynom constructor


    }

    //----------to map-------------//
    //putting polynom values in map for later use with adding and substructing
    private Map<Integer, Double> toMap() {

        Map<Integer, Double> map = new HashMap<>();
        for (Term term : this.polynom) {
            int exp = term.getExponent();
            double coef = term.getCoefficient();
            map.put(exp, map.getOrDefault(exp, 0.0) + coef);
        }
        return map;
    }

    public Polynom derivative() {
        ArrayList<Term> derivedTerms = new ArrayList<>();
//creating new values after derivative
        for (Term term : this.polynom) {
            double coef = term.getCoefficient();
            int exp = term.getExponent();
            if (exp != 0) {//if the exponent is not zero we will calculate and add
                double newCoef = coef * exp;
                int newExp = exp - 1;
                derivedTerms.add(new Term(newCoef, newExp));//adding new values after calculation
            }
            //exp=0 move on in the loop
        }
        //putting the new values in 2 arrays to send the polynom constructor
        double[] coefs = new double[derivedTerms.size()];
        int[] exps = new int[derivedTerms.size()];
        for (int i = 0; i < derivedTerms.size(); i++) {
            coefs[i] = derivedTerms.get(i).getCoefficient();
            exps[i] = derivedTerms.get(i).getExponent();
        }
        return new Polynom(coefs, exps);//new polynom after derivative
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)//if its the same object in the memory
            return true;
        if (obj == null || this.getClass() != obj.getClass())//not the same type
            return false;
        Polynom other = (Polynom) obj;
        if (this.size() != other.size()) {
            return false;
        }
        for (int i = 0; i < this.size(); i++) {
            Term t1 = this.getTerm(i);
            Term t2 = other.getTerm(i);
            if (!t1.equals(t2))
                return false;
        }
        return true;


    }

    public static Polynom readPolynomFromUser(Scanner scan, String which) {

        double[] coefs;
        int[] exps;
        while (true) {
            System.out.println("Please enter the " + which + " polynom as: coefficient exponent coefficient exponent ...");
            String line = scan.nextLine();
            String[] input = line.trim().split("\\s+");
            if (input.length % 2 != 0) {
                System.out.println("Wrong input total numbers should be even");//i didnt throw exception here to give the user more chances to put legal input
                continue;


            }
            int n = input.length / 2;
            coefs = new double[n];
            exps = new int[n];
            for (int i = 0; i < n; i++) {
                coefs[i] = Double.parseDouble(input[2 * i]);
                exps[i] = Integer.parseInt(input[2 * i + 1]);
            }
            break;
        }

        return new Polynom(coefs, exps);

    }
}























