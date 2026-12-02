package org.mycore.oai.pmh.dataprovider;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.mycore.oai.pmh.Argument;
import org.mycore.oai.pmh.BadArgumentException;
import org.mycore.oai.pmh.BadArgumentException.Type;
import org.mycore.oai.pmh.DateUtils;
import org.mycore.oai.pmh.Granularity;
import org.mycore.oai.pmh.Identify;
import org.mycore.oai.pmh.OAIIdentifierDescription;
import org.mycore.oai.pmh.OAIUtils;

/**
 * OAI-PMH request abstraction.
 *
 * @author Matthias Eichner
 */
public class OAIRequest {

    /**
     * Describes how an argument is used by a verb.
     */
    public enum ArgumentType {
        /** The argument may be present. */
        OPTIONAL,
        /** The argument must be present. */
        REQUIRED,
        /** The argument may be present, but then it must be the only argument besides the verb. */
        EXCLUSIVE
    }

    private String verb;

    private String identifier;

    private String metadataPrefix;

    private String from;

    private String until;

    private String set;

    private String resumptionToken;

    private BadArgumentException badArgumentException;

    /**
     * Returns the verb of this request.
     *
     * @return the verb
     */
    public String getVerb() {
        return verb;
    }

    /**
     * Returns the identifier argument.
     *
     * @return the identifier or null if not set
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Returns the metadataPrefix argument.
     *
     * @return the metadata prefix or null if not set
     */
    public String getMetadataPrefix() {
        return metadataPrefix;
    }

    /**
     * Returns the from argument as passed in the request.
     *
     * @return the from date as string or null if not set
     */
    public String getFromAsString() {
        return this.from;
    }

    /**
     * Returns the until argument as passed in the request.
     *
     * @return the until date as string or null if not set
     */
    public String getUntilAsString() {
        return this.until;
    }

    /**
     * Returns the parsed from argument.
     *
     * @return the from date or null if not set
     */
    public Instant getFrom() {
        return DateUtils.parse(this.from);
    }

    /**
     * Returns the parsed until argument.
     *
     * @return the until date or null if not set
     */
    public Instant getUntil() {
        return DateUtils.parse(this.until);
    }

    /**
     * Returns the until argument as inclusive upper bound. If the until date has day granularity,
     * the end of that day (UTC) is returned.
     *
     * @return the calculated until date or null if not set
     */
    public Instant getUntilCalculated() {
        if (this.until == null) {
            return null;
        }
        Granularity untilGranularity = DateUtils.guessGranularity(this.until);
        if (Granularity.YYYY_MM_DD.equals(untilGranularity)) {
            return LocalDate.parse(this.until).atTime(LocalTime.MAX).toInstant(ZoneOffset.UTC);
        }
        return getUntil();
    }

    /**
     * Returns the resumptionToken argument.
     *
     * @return the resumption token or null if not set
     */
    public String getResumptionToken() {
        return resumptionToken;
    }

    /**
     * Returns the set argument.
     *
     * @return the set spec or null if not set
     */
    public String getSet() {
        return set;
    }

    /**
     * Creates a new oai request by verb.
     *
     * @param verb the request verb
     */
    public OAIRequest(String verb) {
        this.verb = verb;
    }

    /**
     * Creates a new oai request by a map of url request parameters.
     *
     * @param parameterMap a map of request parameters
     */
    public OAIRequest(Map<String, List<String>> parameterMap) {
        try {
            this.setArgument(Argument.VERB, parameterMap.get(Argument.VERB.value()));
            this.setArgument(Argument.IDENTIFIER, parameterMap.get(Argument.IDENTIFIER.value()));
            this.setArgument(Argument.METADATA_PREFIX, parameterMap.get(Argument.METADATA_PREFIX.value()));
            this.setArgument(Argument.FROM, parameterMap.get(Argument.FROM.value()));
            this.setArgument(Argument.UNTIL, parameterMap.get(Argument.UNTIL.value()));
            this.setArgument(Argument.SET, parameterMap.get(Argument.SET.value()));
            this.setArgument(Argument.RESUMPTION_TOKEN, parameterMap.get(Argument.RESUMPTION_TOKEN.value()));
        } catch (BadArgumentException bae) {
            // is temporary stored until checkBadArgument is called
            this.badArgumentException = bae;
            return;
        }
        // check invalid parameters
        parameterMap.remove(Argument.VERB.value());
        parameterMap.remove(Argument.IDENTIFIER.value());
        parameterMap.remove(Argument.METADATA_PREFIX.value());
        parameterMap.remove(Argument.FROM.value());
        parameterMap.remove(Argument.UNTIL.value());
        parameterMap.remove(Argument.SET.value());
        parameterMap.remove(Argument.RESUMPTION_TOKEN.value());
        if (!parameterMap.isEmpty()) {
            Set<String> set = parameterMap.keySet();
            // is temporary stored until checkBadArgument is called
            this.badArgumentException = new BadArgumentException(Type.INVALID, set.toArray(new String[0]));
        }
    }

    private void setArgument(Argument arg, List<String> valueList) throws BadArgumentException {
        if (valueList == null || valueList.isEmpty()) {
            return;
        } else if (valueList.size() > 1) {
            throw new BadArgumentException(Type.REPEATED, arg.value());
        }
        this.setArgument(arg, valueList.get(0));
    }

    /**
     * Sets a new argument.
     *
     * @param arg the argument to set
     * @param value the new value of the argument
     * @throws BadArgumentException if the argument is invalid
     */
    public void setArgument(Argument arg, String value) throws BadArgumentException {
        if (Argument.VERB.equals(arg)) {
            this.verb = value;
        } else if (Argument.IDENTIFIER.equals(arg)) {
            this.identifier = value;
        } else if (Argument.METADATA_PREFIX.equals(arg)) {
            this.metadataPrefix = value;
        } else if (Argument.FROM.equals(arg)) {
            this.from = value;
        } else if (Argument.UNTIL.equals(arg)) {
            this.until = value;
        } else if (Argument.SET.equals(arg)) {
            this.set = value;
        } else if (Argument.RESUMPTION_TOKEN.equals(arg)) {
            this.resumptionToken = value;
        } else {
            throw new BadArgumentException(BadArgumentException.Type.INVALID, arg.value());
        }
    }

    /**
     * Checks if the request includes illegal arguments or is missing required arguments.
     * This method should be called by the {@link OAIProvider}. There is no need to call
     * it manually. 
     *
     * @param argMap map of valid arguments and argument types of the current verb
     * @param oaiAdapter the adapter used to check dates and identifiers against the repository description
     * @throws BadArgumentException if the request contains a bad argument
     */
    public void checkBadArgument(Map<Argument, ArgumentType> argMap, OAIAdapter oaiAdapter)
        throws BadArgumentException {
        if (this.badArgumentException != null) {
            throw this.badArgumentException;
        }
        Collection<Argument> requestArgCollection = getArguments().keySet();
        Identify identify = oaiAdapter.getIdentify();
        checkIllegalArguments(argMap, requestArgCollection);
        checkRequiredAndExclusiveArguments(argMap, requestArgCollection);
        checkDates(identify);
        checkIdentifier(identify);
    }

    private void checkRequiredAndExclusiveArguments(Map<Argument, ArgumentType> argMap,
        Collection<Argument> requestArgCollection) throws BadArgumentException {
        List<Argument> missingArgumentList = new ArrayList<>();
        Argument exclusiveArgument = null;
        for (Map.Entry<Argument, ArgumentType> entry : argMap.entrySet()) {
            Argument arg = entry.getKey();
            ArgumentType type = entry.getValue();
            // check for required
            if (type.equals(ArgumentType.REQUIRED) && !requestArgCollection.contains(arg)) {
                missingArgumentList.add(arg);
            }
            // check for exclusive
            if (type.equals(ArgumentType.EXCLUSIVE) && requestArgCollection.contains(arg)) {
                exclusiveArgument = arg;
            }
        }
        // exclusive
        if (exclusiveArgument != null) {
            if (requestArgCollection.size() != 1) {
                List<Argument> tempList = new ArrayList<>(requestArgCollection);
                tempList.remove(exclusiveArgument);
                throw new BadArgumentException(Type.INVALID, toStringArray(tempList));
            }
        } else {
            // required
            int missArgSize = missingArgumentList.size();
            if (missArgSize > 0) {
                throw new BadArgumentException(Type.MISSING, toStringArray(missingArgumentList));
            }
        }
    }

    private void checkIdentifier(Identify identify) throws BadArgumentException {
        if (isIdentifier() && !OAIUtils.checkIdentifier(this.identifier, identify)) {
            OAIIdentifierDescription idDesc = OAIUtils.getIdentifierDescription(identify);
            if (idDesc != null) {
                throw new BadArgumentException("Identifier must start with " + idDesc.getPrefix());
            } else {
                throw new BadArgumentException("Identifier must start with oai:");
            }
        }
    }

    private void checkDates(Identify identify) throws BadArgumentException {
        Instant from = null;
        Instant until = null;
        Granularity granularity = identify.getGranularity();
        if (isFromDateSet()) {
            from = checkDate(this.from, granularity, Argument.FROM);
        }
        if (isUntilDateSet()) {
            until = checkDate(this.until, granularity, Argument.UNTIL);
        }
        if (from != null && until != null) {
            if (from.isAfter(until)) {
                throw new BadArgumentException("The 'from' date must be less than or equal to the 'to' date.!");
            }
            Granularity fromGranularity = DateUtils.guessGranularity(this.from);
            Granularity untilGranularity = DateUtils.guessGranularity(this.until);
            if (!fromGranularity.equals(untilGranularity)) {
                throw new BadArgumentException("The from and until date granularity have to be equal!");
            }
        }
    }

    private void checkIllegalArguments(Map<Argument, ArgumentType> argMap,
        Collection<Argument> requestArgCollection) throws BadArgumentException {
        for (Argument requestArgument : requestArgCollection) {
            if (!argMap.containsKey(requestArgument)) {
                throw new BadArgumentException(Type.INVALID, requestArgument.toString());
            }
        }
    }

    private Instant checkDate(String dateAsString, Granularity reposGranularity, Argument argument)
        throws BadArgumentException {
        Granularity dateGranularity = DateUtils.guessGranularity(dateAsString);
        if (Granularity.YYYY_MM_DD_THH_MM_SS_Z.equals(dateGranularity)
            && Granularity.YYYY_MM_DD.equals(reposGranularity)) {
            throw getBadDateException(dateAsString, reposGranularity, argument);
        }
        try {
            return DateUtils.parse(dateAsString);
        } catch (Exception exc) {
            BadArgumentException badDateException = getBadDateException(dateAsString, reposGranularity, argument);
            badDateException.initCause(exc);
            throw badDateException;
        }
    }

    private BadArgumentException getBadDateException(String dateAsString, Granularity reposGranularity,
        Argument argument) {
        return new BadArgumentException("Bad argument '" + argument.value() + "': " + dateAsString + ". This repository"
            + " only supports dates in the form of " + reposGranularity.toString() + ".");
    }

    private String[] toStringArray(List<Argument> argList) {
        String[] stringArray = new String[argList.size()];
        for (int i = 0; i < argList.size(); i++) {
            stringArray[i] = argList.get(i).value();
        }
        return stringArray;
    }

    private Map<Argument, String> getArguments() {
        Map<Argument, String> argumentList = new EnumMap<>(Argument.class);
        if (isIdentifier()) {
            argumentList.put(Argument.IDENTIFIER, this.identifier);
        }
        if (isMetadataPrefix()) {
            argumentList.put(Argument.METADATA_PREFIX, this.metadataPrefix);
        }
        if (isFromDateSet()) {
            argumentList.put(Argument.FROM, this.from);
        }
        if (isUntilDateSet()) {
            argumentList.put(Argument.UNTIL, this.until);
        }
        if (isSet()) {
            argumentList.put(Argument.SET, this.set);
        }
        if (isResumptionToken()) {
            argumentList.put(Argument.RESUMPTION_TOKEN, this.resumptionToken);
        }
        return argumentList;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("verb: ").append(this.verb).append("; ");
        for (Map.Entry<Argument, String> entry : getArguments().entrySet()) {
            builder.append(entry.getKey().value()).append(": ").append(entry.getValue()).append("; ");
        }
        return builder.toString();
    }

    /**
     * Checks if the identifier is set.
     *
     * @return true if set
     */
    public boolean isIdentifier() {
        return this.identifier != null && this.identifier.length() > 0;
    }

    /**
     * Checks if the metadata prefix is set.
     *
     * @return true if set
     */
    public boolean isMetadataPrefix() {
        return this.metadataPrefix != null && this.metadataPrefix.length() > 0;
    }

    /**
     * Checks if the from date is set.
     *
     * @return true if set
     */
    public boolean isFromDateSet() {
        return this.from != null && this.from.length() > 0;
    }

    /**
     * Checks if the from date is set.
     *
     * @return true if set
     */
    public boolean isUntilDateSet() {
        return this.until != null && this.until.length() > 0;
    }

    /**
     * Checks if a set is set.
     *
     * @return true if set
     */
    public boolean isSet() {
        return set != null && set.length() > 0;
    }

    /**
     * Checks if the resumption token is set.
     *
     * @return true if set
     */
    public boolean isResumptionToken() {
        return resumptionToken != null && this.resumptionToken.length() > 0;
    }

}
