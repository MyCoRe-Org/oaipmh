package org.mycore.oai.pmh;

/**
 * Date granularity. OAI PMH supports UTC date format in form of YYYY-MM-DD and YYYY-MM-DD HH:MM:SS.
 * 
 * @author Matthias Eichner
 */
public enum Granularity {

    /** Day granularity: <code>YYYY-MM-DD</code>. */
    YYYY_MM_DD,

    /** Seconds granularity: <code>YYYY-MM-DDThh:mm:ssZ</code>. */
    YYYY_MM_DD_THH_MM_SS_Z,

    /**
     * Determines the granularity per date: day granularity if the time is midnight UTC,
     * seconds granularity otherwise.
     */
    AUTO;

    @Override
    public String toString() {
        return this.equals(YYYY_MM_DD) ? "YYYY-MM-DD" : "YYYY-MM-DD'T'HH:MM:SS'Z";
    }

}
