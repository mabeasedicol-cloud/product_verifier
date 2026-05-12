package com.example.prodcheck;

import java.util.HashMap;
import java.util.Map;
import android.util.Log;

public class ProductDetails {

    private static final Map<String, String> detailsMap = new HashMap<>();

    static {
        detailsMap.put("The Originote Brightening Moisturizer",
                "Registration Number:NN-1000013244168\n" +
                        "PRODUCT NAME:The Originote Brightening Moisturizer\n" +
                        "PRODUCT VERIFICATION:FDA Approved / FDA Listed\n "+
                        "BRAND NAME:The Originote\n" +
                        "PRODUCT VARIANTS:N/A\n" +
                        "COMPANY NAME:GOODSALE TECH CO., INC.\n" +
                        "ISSUANCE DATE:07 August 2024\n" +
                        "EXPIRY DATE:07 August 2027");

        detailsMap.put("Silka Whitening Lotion SPF 6 Papaya",
                "Registration Number:NN-1000007631611\n" +
                        "PRODUCT NAME:Silka Whitening Lotion SPF 6 - Papaya\n" +
                        "PRODUCT VERIFICATION:FDA Approved / FDA Listed\n "+
                        "BRAND NAME:Silka\n" +
                        "PRODUCT VARIANTS: N/A\n" +
                        "COMPANY NAME:Cosmetique Asia Corporation\n" +
                        "ISSUANCE DATE:16 April 2021\n" +
                        "EXPIRY DATE:16 April 2024");

        detailsMap.put("PERFECT SKIN SUNBLOCK GEL CREAM",
                "Registration Number:NN-1000010350806\n" +
                        "PRODUCT NAME:Perfect Skin Sunblock Gel Cream Extra Glowing Maintenance\n" +
                        "PRODUCT VERIFICATION:FDA Approved / FDA Listed\n"+
                        "BRAND NAME:Perfect Skin All Naturals\n" +
                        "PRODUCT VARIANTS:10g\n" +
                        "COMPANY NAME:KRU BUSINESS MULTIVENTURES\n" +
                        "ISSUANCE DATE:04 November 2022\n" +
                        "EXPIRY DATE:04 November 2023");

        detailsMap.put("AVON CARE HYDRATING BODY MILK",
                "Registration Number:NN-1000004373765\n" +
                        "PRODUCT NAME:Avon Care Hydrating Body Milk Hand & Body Lotion\n" +
                        "PRODUCT VERIFICATION:FDA Approved / FDA Listed\n"+
                        "BRAND NAME:AVON\n" +
                        "PRODUCT VARIANTS:NOT APPLICABLE\n" +
                        "COMPANY NAME:AVON PRODUCTS MFG., INC.\n" +
                        "ISSUANCE DATE:28 April 2022\n" +
                        "EXPIRY DATE:28 April 2025");

        detailsMap.put("LUXE ORGANIX CICA SOOTHING GEL",
                "Registration Number:NN-1000012885175\n" +
                        "PRODUCT NAME:Luxe Organix Cica Soothing Gel For All Type of Skin\n" +
                        "PRODUCT VERIFICATION:FDA Approved / FDA Listed\n"+
                        "BRAND NAME:LUXE ORGANIX\n" +
                        "PRODUCT VARIANTS:CENTELLA ASIATICA\n" +
                        "COMPANY NAME:CY PACIFIC CONSOLIDATED, INC.\n" +
                        "ISSUANCE DATE:09 August 2024\n" +
                        "EXPIRY DATE:09 August 2027");
    }

    public static String getProductInfo(String label) {
        String normalizedLabel = label.trim().toLowerCase();
        Log.d("ProductDetails", "Searching for: '" + normalizedLabel + "'");

        for (Map.Entry<String, String> entry : detailsMap.entrySet()) {
            String mapKey = entry.getKey().toLowerCase().trim();
            Log.d("ProductDetails", "Checking against: '" + mapKey + "'");

            // Allow partial match in either direction
            if (normalizedLabel.contains(mapKey) || mapKey.contains(normalizedLabel)) {
                return entry.getValue();
            }
        }
        return "Not Found in the FDA Database.";
    }
}
