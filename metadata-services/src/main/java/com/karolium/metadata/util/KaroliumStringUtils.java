package com.karolium.metadata.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Class Contains Methods to Perform Multiple Actions on String
 *
 * @author Shivling Bhandare
 */
public final class KaroliumStringUtils {

    /**
     * UcbosStringUtils Constructor
     */
    private KaroliumStringUtils() {
    }

    // String Utility Methods

    /**
     * Extract the child from the given path
     *
     * @param path the file path
     * @return the extracted child name
     */
    public static String getChildname(final String path) {
        return StringUtils.getFilename(path);
    }

    /**
     * Check whether the given object is empty or null.
     *
     * @param object to check empty or null
     * @return true if string is empty or null
     */
    public static boolean isEmptyOrNull(final Object object) {
        return StringUtils.isEmpty(object);
    }

    /**
     * Get DataType of the input String, this method works for string, double,flowat,int and boolean type of string
     *
     * @param inputString Find datatype of this string
     * @return DataType of Input String
     */
    public static String getDataTypeOfInputStringContents(String inputString) {

        Map<String, String> regExMap = new HashMap<>();
        regExMap.put("double", "(^\\\\d+$|^[0-9]*\\.?[0-9]+$)");
        regExMap.put("boolean", "(true|false)");

        for (Map.Entry<String, String> maEntry : regExMap.entrySet()) {

            if (inputString.matches(maEntry.getValue())) {

                return maEntry.getKey();

            }

        }

        return "string";

    }

    // XML, XPath Utility Methods

    /**
     * Check if String contains Item from Array. This method is mainly for inventory service where # is getting encoded.
     *
     * @param objectURI Object URI to check any exclude char
     * @param excludeChars Array of String
     * @return true if object uri contains exclude char
     */
    public static boolean isStringContainsItemsfromArray(String objectURI, String[] excludeChars) {

        return Arrays.stream(excludeChars).anyMatch(objectURI::contains);

    }

    // Collection Utility Methods

    /**
     * Check whether the given collection is empty or null.
     *
     * @param collection to check empty or null
     * @return true if Collection is empty or null
     */
    public static boolean isCollectionEmptyOrNull(final Collection<?> collection) {

        return CollectionUtils.isEmpty(collection);

    }

    /**
     * Check Whether the Given Collection Contains any Value
     *
     * @param collection Collection to check for the values
     * @return true if collection contains any value, false otherwise
     */
    public static boolean isCollectionContainsValues(final Collection<?> collection) {

        return !(isCollectionEmptyOrNull(collection) || collection.stream().anyMatch(values -> values == null
            || values == ""));

    }

    /**
     * Check whether the given Map is empty or null.
     *
     * @param map to check empty or null
     * @return true if Collection is empty or null
     */
    public static boolean isMapEmptyOrNull(Map<?, ?> map) {
        return CollectionUtils.isEmpty(map);
    }

    /**
     * Build Comma Separated Values from List
     *
     * @param values list of values
     * @return comma separated values as String
     */
    public static String getCommaSeparatedStringFromList(List<String> values) {

        if (KaroliumStringUtils.isCollectionEmptyOrNull(values)) {

            return "";

        }

        return values.stream().filter(Objects::nonNull).filter(s -> !s.isEmpty()).map(value -> "\""
                + KaroliumStringUtils.getEncodedValue(value) + "\"")
            .collect(Collectors.joining(","));

    }

    /**
     * Method to convert String of Map to Map object
     *
     * @param values string of map
     * @return Map object
     * @throws JsonProcessingException Exception to be thrown on failure
     */
    public static Map<String, String> getMapFromStringMap(String values) throws JsonProcessingException {

        return new ObjectMapper().readValue(values, HashMap.class);

    }

    /**
     * Method to find common elements between two list
     *
     * @param list1 value of list
     * @param list2 value of list
     * @return list of common elements between two list
     */
    public static List<String> findCommonElements(List<String> list1, List<String> list2) {

        return list1.stream().filter(list2::contains).collect(Collectors.toList());

    }

    /**
     * Method to replace " and  & value.
     *
     * @param value the value
     * @return the string
     */
    public static String getEncodedValue(String value) {

        return value.replace("&", "&amp;").replace("\"", "&quot;");

    }

    /**
     * Method to split string value based on "." delimiter
     *
     * @param value string to be split
     * @return the string
     */
    public static String splitStringValueBasedOnDotDelimiter(String value) {

        StringTokenizer tokenizer = new StringTokenizer(value, ".");

        while (tokenizer.hasMoreTokens()) {

            value = tokenizer.nextToken();
            break;

        }

        return value;

    }

}
