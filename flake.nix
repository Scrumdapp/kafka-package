# SPDX-License-Identifier: Unlicense
{
  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-26.11";
    flake-parts.url = "github:hercules-ci/flake-parts";
    systems.url = "github:nix-systems/default";
    scrumdapp-tools.url = "github:scrumdapp/tools";
  };

  outputs =
    inputs@{ flake-parts, ... }:
    flake-parts.lib.mkFlake { inherit inputs; } {

      systems = import inputs.systems;

      perSystem =
        {
          system,
          pkgs,
          inputs',
          ...
        }:
        let
          jdk = pkgs.openjdk21_headless;

          maven = pkgs.maven.override {
            jdk_headless = jdk;
          };

          gradle = pkgs.gradle_8;

          scrumtools = inputs'.scrumdapp-tools.packages;
        in
        {
          devShells.default = pkgs.mkShell {
            packages = [
              jdk
              scrumtools.pgroll-generator

              # jdtls is pinned to jdk25 upstream; it can still target Java 21 projects.
              pkgs.jdt-language-server

              # Add this if you use Gradle Kotlin DSL.
              (pkgs.kotlin-language-server.override {
                openjdk = jdk;
                inherit maven gradle;
              })
            ];
          };
        };

    };
}
