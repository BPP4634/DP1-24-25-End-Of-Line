import { formValidators } from "../../validators/formValidators";

export const createMatchForm = [
  // TODO: añadir más validadores
  {
    tag: "Name",
    name: "name",
    type: "text",
    defaultValue: "",
    isRequired: true,
    validators: [formValidators.notEmptyValidator],
  },
  {
    tag: "Maximum number of players",
    name: "maxPlayers",
    type: "text",
    defaultValue: "8",
    isRequired: true,
    validators: [formValidators.notEmptyValidator],
  },

  {
    tag: "Match mode",
    name: "mode",
    type: "select",
    values: ["Battle Royale", "Cooperativo"],
    defaultValue: "Battle Royale",
    isRequired: true,
    validators: [formValidators.notEmptyValidator, formValidators.notNoneTypeValidator],
  },
];