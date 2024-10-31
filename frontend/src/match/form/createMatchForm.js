import { formValidators } from "../../validators/formValidators";

export const createMatchForm = [
  //TODO: añadir más validadores
    {
      tag: "Name",
      name: "name",
      type: "text",
      defaultValue: "",
      isRequired: true,
      validators: [formValidators.notEmptyValidator],
    },
    {
      tag: "Maximum number of Players",
      name: "maxPlayers",
      type: "text",
      defaultValue: "8",
      isRequired: true,
      validators: [formValidators.notEmptyValidator],
    },
    
    {
      tag: "Game Mode",
      name: "gameMode",
      type: "select",
      values: ["Battle Royale", "Cooperativo"],
      defaultValue: "Cooperativo",
      isRequired: true,
      validators: [formValidators.notEmptyValidator, formValidators.notNoneTypeValidator],
    },
  ];