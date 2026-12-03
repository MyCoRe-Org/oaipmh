/*
 * This file is part of ***  M y C o R e  ***
 * See http://www.mycore.de/ for details.
 *
 * MyCoRe is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * MyCoRe is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with MyCoRe.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.mycore.oai.pmh.dataprovider.impl;

import java.util.EnumMap;
import java.util.Map;

import org.mycore.oai.pmh.Argument;
import org.mycore.oai.pmh.dataprovider.OAIAdapter;
import org.mycore.oai.pmh.dataprovider.OAIRequest.ArgumentType;

/**
 * Base class for the <code>ListRecords</code> and <code>ListIdentifiers</code> handlers which share
 * the same arguments.
 */
public abstract class ListDataHandler extends ListRequestsHandler {

    private static final Map<Argument, ArgumentType> ARGUMENT_MAP = new EnumMap<>(Argument.class);

    static {
        ARGUMENT_MAP.put(Argument.FROM, ArgumentType.OPTIONAL);
        ARGUMENT_MAP.put(Argument.UNTIL, ArgumentType.OPTIONAL);
        ARGUMENT_MAP.put(Argument.METADATA_PREFIX, ArgumentType.REQUIRED);
        ARGUMENT_MAP.put(Argument.SET, ArgumentType.OPTIONAL);
        ARGUMENT_MAP.put(Argument.RESUMPTION_TOKEN, ArgumentType.EXCLUSIVE);
    }

    @Override
    public Map<Argument, ArgumentType> getArgumentMap() {
        return ARGUMENT_MAP;
    }

    /**
     * Creates a new handler.
     *
     * @param oaiAdapter the adapter which provides access to the repository content
     */
    public ListDataHandler(OAIAdapter oaiAdapter) {
        super(oaiAdapter);
    }

}
