package org.factoriaf5.rna_transcription;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class RnaTranscription {

    String transcribe(String dnaStrand) {

        if (dnaStrand.isEmpty())
            return "";

        List<String> dnaList = new ArrayList<String>(Arrays.asList(dnaStrand.split("")));
        List<String> rnaList = new ArrayList<>();

        Map<String, String> dictionary = Map.of(
                "A", "U",
                "C", "G",
                "G", "C",
                "T", "A");

        dnaList.forEach(nucleotid -> {
            rnaList.add(dictionary.get(nucleotid));
        });
        return String.join("", rnaList);
    }

}
