package salon.util;

import java.text.DecimalFormat;

public class FormatUtil {

    public static String rupiah(double nilai) {
        DecimalFormat df = new DecimalFormat("#,###");
        return "Rp " + df.format(nilai);
    }
}
