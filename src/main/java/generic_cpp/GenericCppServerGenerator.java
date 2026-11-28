/*
    This file is part of generic-cpp.

    sasCore is free software: you can redistribute it and/or modify
    it under the terms of the Lesser GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    sasCore is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Lesser General Public License for more details.

    You should have received a copy of the GNU Lesser General Public License
    along with sasCore.  If not, see <http://www.gnu.org/licenses/>
 */

package generic_cpp;

import org.openapitools.codegen.*;

public class GenericCppServerGenerator extends GenericCppGenerator
{
    public CodegenType getTag()
    {
        return CodegenType.SERVER;
    }

    public String getName()
    {
        return "generic-cpp-server";
    }

    public String getHelp()
    {
        return "Generates a generic-cpp server library.";
    }

    public GenericCppServerGenerator()
    {
        super();

        outputFolder = "generated-code/generic-cpp-server";

        templateDir = "generic-cpp-server";
    }
}
