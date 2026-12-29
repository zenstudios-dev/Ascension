package com.zenstudios.ascension;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.zenstudios.zenlib.api.ZenLibApi;
import com.zenstudios.zenlib.api.ZenVersion;
import org.junit.jupiter.api.Test;

final class AscensionPluginTest {

  @Test
  void acceptsCompatibleZenLibApi() {
    ZenLibApi api = mock(ZenLibApi.class);
    when(api.isApiCompatible(AscensionPlugin.MINIMUM_ZENLIB_VERSION)).thenReturn(true);

    assertTrue(AscensionPlugin.verifyZenLib(api).isPresent());
  }

  @Test
  void rejectsMissingOrIncompatibleZenLibApi() {
    assertTrue(AscensionPlugin.verifyZenLib(null).isEmpty());

    ZenLibApi incompatible = mock(ZenLibApi.class);
    when(incompatible.apiVersion()).thenReturn(ZenVersion.parse("0.2.0"));
    when(incompatible.isApiCompatible(AscensionPlugin.MINIMUM_ZENLIB_VERSION)).thenReturn(false);

    assertTrue(AscensionPlugin.verifyZenLib(incompatible).isEmpty());
  }
}
