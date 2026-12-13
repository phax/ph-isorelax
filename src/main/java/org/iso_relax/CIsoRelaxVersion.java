/*
 * Copyright (c) 2001-2002, SourceForge ISO-RELAX Project
 * (ASAMI Tomoharu, Daisuke Okajima, Kohsuke Kawaguchi, and MURATA Makoto)
 *
 * Copyright (C) 2016-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.iso_relax;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Contains the version of the ph-isorelax library.
 *
 * @author Philip Helger
 * @since 1.2.0
 */
public final class CIsoRelaxVersion
{
  /** Current version - from properties file */
  public static final String BUILD_VERSION;
  /** Build timestamp - from properties file */
  public static final String BUILD_TIMESTAMP;

  static
  {
    String sProjectVersion = null;
    String sProjectTimestamp = null;
    try (final InputStream aIS = CIsoRelaxVersion.class.getClassLoader ().getResourceAsStream ("ph-isorelax-version.properties"))
    {
      if (aIS != null)
      {
        final Properties aProps = new Properties ();
        aProps.load (new InputStreamReader (aIS, StandardCharsets.UTF_8));
        sProjectVersion = aProps.getProperty ("version");
        sProjectTimestamp = aProps.getProperty ("timestamp");
      }
    }
    catch (final IOException ex)
    {
      // Handled below
    }
    if (sProjectVersion == null)
    {
      sProjectVersion = "undefined";
    }
    BUILD_VERSION = sProjectVersion;
    if (sProjectTimestamp == null)
    {
      sProjectTimestamp = "undefined";
    }
    BUILD_TIMESTAMP = sProjectTimestamp;
  }

  private CIsoRelaxVersion ()
  {}
}
