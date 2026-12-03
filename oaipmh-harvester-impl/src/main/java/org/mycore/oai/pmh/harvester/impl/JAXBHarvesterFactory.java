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

package org.mycore.oai.pmh.harvester.impl;

import java.net.URL;

import jakarta.xml.bind.JAXBException;

import org.mycore.oai.pmh.harvester.HarvestException;
import org.mycore.oai.pmh.harvester.Harvester;
import org.mycore.oai.pmh.harvester.HarvesterConfig;
import org.mycore.oai.pmh.harvester.HarvesterFactory;

/**
 * {@link HarvesterFactory} creating {@link JAXBHarvester} instances.
 */
public class JAXBHarvesterFactory implements HarvesterFactory {
    @Override public Harvester getHarvester(URL oaiURL, HarvesterConfig config) throws HarvestException {
        try {
            return new JAXBHarvester(oaiURL, config);
        } catch (JAXBException e) {
            throw new HarvestException(e);
        }
    }
}
